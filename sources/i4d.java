// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBox;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class i4d extends FrameLayout implements fwb {
    public int a;
    public boolean b;
    public final h4d[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public i4d(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new h4d[i];
        final int i2 = 0;
        while (true) {
            h4d[] h4dVarArr = this.c;
            if (i2 >= h4dVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = k10.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(nwb.x0(null, nwb.Ai, false));
                return;
            }
            final h4d h4dVar = new h4d(this, context);
            h4dVarArr[i2] = h4dVar;
            h4dVar.setClipToOutline(true);
            addView(h4dVar);
            h4dVar.setOnClickListener(new ue((Object) this, (Object) h4dVar, i2, (byte) 22));
            h4dVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: g4d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return i4d.this.b(h4dVar.h, i3);
                }
            });
            i2++;
        }
    }

    public abstract void a(int i, Object obj);

    public boolean b(Object obj, int i) {
        return false;
    }

    public final void c(int i, boolean z, boolean z2) {
        h4d h4dVar = this.c[i];
        uc0 uc0Var = h4dVar.a;
        CheckBox checkBox = h4dVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = h4dVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            h4dVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            h4dVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(uc0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(uc0Var, "scaleY", z ? 0.8875f : 1.0f));
            h4dVar.f.setDuration(200L);
            h4dVar.f.addListener(new h9a((byte) 16, h4dVar, z));
            h4dVar.f.start();
        } else {
            uc0Var.setScaleX(z ? 0.8875f : 1.0f);
            uc0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        h4dVar.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(int i, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        this.d = i;
        this.e = z;
        this.f = z2;
        int i2 = 0;
        while (true) {
            h4d[] h4dVarArr = this.c;
            if (i2 >= h4dVarArr.length) {
                return;
            }
            pqc pqcVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                h4d h4dVar = h4dVarArr[i2];
                int M = bm.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                sj sjVar = qqc.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    pqcVar = new pqc(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                h4dVar.setOutlineProvider(pqcVar);
            } else {
                h4dVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            h4dVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            h4dVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        h4d[] h4dVarArr = this.c;
        if (obj == null) {
            h4dVarArr[i2].setVisibility(8);
            h4dVarArr[i2].clearAnimation();
        } else {
            h4dVarArr[i2].setVisibility(0);
            h4dVarArr[i2].a(obj, obj2);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        for (int i = 0; i < this.d; i++) {
            this.c[i].invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.d == 1) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int M = bm.M(12.0f);
        int M2 = this.e ? bm.M(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            h4d[] h4dVarArr = this.c;
            int measuredWidth = h4dVarArr[i5].getMeasuredWidth();
            h4d h4dVar = h4dVarArr[i5];
            h4dVar.layout(M, M2, M + measuredWidth, h4dVar.getMeasuredHeight() + M2);
            M = op9.w(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), js8.B(3.0f, this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, bm.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - bm.M(nq1.j(this.d, 1, 3, 24));
        int i4 = M / this.d;
        boolean z = this.h;
        int M2 = (z == 0 || z == 2 || z == 3) ? bm.M(180.0f) : i4;
        setMeasuredDimension(size, bm.M(this.f ? 12.0f : 3.0f) + (this.e ? bm.M(12.0f) : 0) + M2);
        while (true) {
            byte b = this.d;
            if (i3 >= b) {
                return;
            }
            this.c[i3].measure(View.MeasureSpec.makeMeasureSpec(i3 == b + (-1) ? M : i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
            M -= i4;
            i3++;
        }
    }

    public void setSize(int i) {
        if (this.a != i) {
            this.a = i;
            requestLayout();
        }
    }

    @Override // fwb
    public final void updateColors() {
        try {
            this.s.setColor(nwb.x0(null, nwb.Ai, false));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
