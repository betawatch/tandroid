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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class rzc extends FrameLayout implements qrb {
    public int a;
    public boolean b;
    public final qzc[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public rzc(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new qzc[i];
        final int i2 = 0;
        while (true) {
            qzc[] qzcVarArr = this.c;
            if (i2 >= qzcVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = b00.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(xrb.w0(null, xrb.Ci, false));
                return;
            }
            final qzc qzcVar = new qzc(this, context);
            qzcVarArr[i2] = qzcVar;
            qzcVar.setClipToOutline(true);
            addView(qzcVar);
            qzcVar.setOnClickListener(new ae((Object) this, (Object) qzcVar, i2, (byte) 21));
            qzcVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: pzc
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return rzc.this.b(qzcVar.h, i3);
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
        qzc qzcVar = this.c[i];
        mb0 mb0Var = qzcVar.a;
        CheckBox checkBox = qzcVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = qzcVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            qzcVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            qzcVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(mb0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(mb0Var, "scaleY", z ? 0.8875f : 1.0f));
            qzcVar.f.setDuration(200L);
            qzcVar.f.addListener(new a5a((byte) 16, qzcVar, z));
            qzcVar.f.start();
        } else {
            mb0Var.setScaleX(z ? 0.8875f : 1.0f);
            mb0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        qzcVar.invalidate();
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
            qzc[] qzcVarArr = this.c;
            if (i2 >= qzcVarArr.length) {
                return;
            }
            wlc wlcVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                qzc qzcVar = qzcVarArr[i2];
                int M = hl.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                yi yiVar = xlc.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    wlcVar = new wlc(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                qzcVar.setOutlineProvider(wlcVar);
            } else {
                qzcVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            qzcVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            qzcVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        qzc[] qzcVarArr = this.c;
        if (obj == null) {
            qzcVarArr[i2].setVisibility(8);
            qzcVarArr[i2].clearAnimation();
        } else {
            qzcVarArr[i2].setVisibility(0);
            qzcVarArr[i2].a(obj, obj2);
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
        int M = hl.M(12.0f);
        int M2 = this.e ? hl.M(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            qzc[] qzcVarArr = this.c;
            int measuredWidth = qzcVarArr[i5].getMeasuredWidth();
            qzc qzcVar = qzcVarArr[i5];
            qzcVar.layout(M, M2, M + measuredWidth, qzcVar.getMeasuredHeight() + M2);
            M = jl9.v(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), tn8.E(3.0f, this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, hl.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - hl.M(dp1.h(this.d, 1, 3, 24));
        int i4 = M / this.d;
        boolean z = this.h;
        int M2 = (z == 0 || z == 2 || z == 3) ? hl.M(180.0f) : i4;
        setMeasuredDimension(size, hl.M(this.f ? 12.0f : 3.0f) + (this.e ? hl.M(12.0f) : 0) + M2);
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

    @Override // qrb
    public final void updateColors() {
        try {
            this.s.setColor(xrb.w0(null, xrb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
