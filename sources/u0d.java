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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class u0d extends FrameLayout implements vsb {
    public int a;
    public boolean b;
    public final t0d[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public u0d(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new t0d[i];
        final int i2 = 0;
        while (true) {
            t0d[] t0dVarArr = this.c;
            if (i2 >= t0dVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = m00.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(ctb.w0(null, ctb.Ci, false));
                return;
            }
            final t0d t0dVar = new t0d(this, context);
            t0dVarArr[i2] = t0dVar;
            t0dVar.setClipToOutline(true);
            addView(t0dVar);
            t0dVar.setOnClickListener(new zd((Object) this, (Object) t0dVar, i2, (byte) 22));
            t0dVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: s0d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return u0d.this.b(t0dVar.h, i3);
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
        t0d t0dVar = this.c[i];
        wb0 wb0Var = t0dVar.a;
        CheckBox checkBox = t0dVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = t0dVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            t0dVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            t0dVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(wb0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(wb0Var, "scaleY", z ? 0.8875f : 1.0f));
            t0dVar.f.setDuration(200L);
            t0dVar.f.addListener(new c6a((byte) 16, t0dVar, z));
            t0dVar.f.start();
        } else {
            wb0Var.setScaleX(z ? 0.8875f : 1.0f);
            wb0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        t0dVar.invalidate();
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
            t0d[] t0dVarArr = this.c;
            if (i2 >= t0dVarArr.length) {
                return;
            }
            anc ancVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                t0d t0dVar = t0dVarArr[i2];
                int M = gl.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                xi xiVar = bnc.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    ancVar = new anc(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                t0dVar.setOutlineProvider(ancVar);
            } else {
                t0dVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            t0dVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            t0dVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        t0d[] t0dVarArr = this.c;
        if (obj == null) {
            t0dVarArr[i2].setVisibility(8);
            t0dVarArr[i2].clearAnimation();
        } else {
            t0dVarArr[i2].setVisibility(0);
            t0dVarArr[i2].a(obj, obj2);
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
        int M = gl.M(12.0f);
        int M2 = this.e ? gl.M(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            t0d[] t0dVarArr = this.c;
            int measuredWidth = t0dVarArr[i5].getMeasuredWidth();
            t0d t0dVar = t0dVarArr[i5];
            t0dVar.layout(M, M2, M + measuredWidth, t0dVar.getMeasuredHeight() + M2);
            M = mm9.v(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), yo8.E(3.0f, this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, gl.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - gl.M(pp1.h(this.d, 1, 3, 24));
        int i4 = M / this.d;
        boolean z = this.h;
        int M2 = (z == 0 || z == 2 || z == 3) ? gl.M(180.0f) : i4;
        setMeasuredDimension(size, gl.M(this.f ? 12.0f : 3.0f) + (this.e ? gl.M(12.0f) : 0) + M2);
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

    @Override // vsb
    public final void updateColors() {
        try {
            this.s.setColor(ctb.w0(null, ctb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
