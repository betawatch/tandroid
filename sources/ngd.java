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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class ngd extends FrameLayout implements c6c {
    public int a;
    public boolean b;
    public final mgd[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public ngd(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new mgd[i];
        final int i2 = 0;
        while (true) {
            mgd[] mgdVarArr = this.c;
            if (i2 >= mgdVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = y40.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(j6c.v0(null, j6c.ui, false));
                return;
            }
            final mgd mgdVar = new mgd(this, context);
            mgdVarArr[i2] = mgdVar;
            mgdVar.setClipToOutline(true);
            addView(mgdVar);
            mgdVar.setOnClickListener(new ve((Object) this, (Object) mgdVar, i2, (byte) 22));
            mgdVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: lgd
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return ngd.this.b(mgdVar.h, i3);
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
        mgd mgdVar = this.c[i];
        gd0 gd0Var = mgdVar.a;
        CheckBox checkBox = mgdVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = mgdVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            mgdVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            mgdVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(gd0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(gd0Var, "scaleY", z ? 0.8875f : 1.0f));
            mgdVar.f.setDuration(200L);
            mgdVar.f.addListener(new tsa((byte) 14, mgdVar, z));
            mgdVar.f.start();
        } else {
            gd0Var.setScaleX(z ? 0.8875f : 1.0f);
            gd0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        mgdVar.invalidate();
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
            mgd[] mgdVarArr = this.c;
            if (i2 >= mgdVarArr.length) {
                return;
            }
            s2d s2dVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                mgd mgdVar = mgdVarArr[i2];
                int M = cm.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                tj tjVar = t2d.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    s2dVar = new s2d(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                mgdVar.setOutlineProvider(s2dVar);
            } else {
                mgdVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            mgdVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            mgdVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        mgd[] mgdVarArr = this.c;
        if (obj == null) {
            mgdVarArr[i2].setVisibility(8);
            mgdVarArr[i2].clearAnimation();
        } else {
            mgdVarArr[i2].setVisibility(0);
            mgdVarArr[i2].a(obj, obj2);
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
        int M = cm.M(12.0f);
        int M2 = this.e ? cm.M(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            mgd[] mgdVarArr = this.c;
            int measuredWidth = mgdVarArr[i5].getMeasuredWidth();
            mgd mgdVar = mgdVarArr[i5];
            mgdVar.layout(M, M2, M + measuredWidth, mgdVar.getMeasuredHeight() + M2);
            M = le9.w(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(3.0f) + this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, cm.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - cm.M(fr1.i(this.d, 1, 3, 24));
        int i4 = M / this.d;
        boolean z = this.h;
        int M2 = (z == 0 || z == 2 || z == 3) ? cm.M(180.0f) : i4;
        setMeasuredDimension(size, cm.M(this.f ? 12.0f : 3.0f) + (this.e ? cm.M(12.0f) : 0) + M2);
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

    @Override // c6c
    public final void updateColors() {
        try {
            this.s.setColor(j6c.v0(null, j6c.ui, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
