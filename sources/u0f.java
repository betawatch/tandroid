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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class u0f extends FrameLayout implements ypd {
    public int a;
    public boolean b;
    public final t0f[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public u0f(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new t0f[i];
        final int i2 = 0;
        while (true) {
            t0f[] t0fVarArr = this.c;
            if (i2 >= t0fVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = w50.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(fqd.v0(null, fqd.ui, false));
                return;
            }
            final t0f t0fVar = new t0f(this, context);
            t0fVarArr[i2] = t0fVar;
            t0fVar.setClipToOutline(true);
            addView(t0fVar);
            t0fVar.setOnClickListener(new vf((Object) this, (Object) t0fVar, i2, (byte) 22));
            t0fVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: s0f
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return u0f.this.b(t0fVar.h, i3);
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
        t0f t0fVar = this.c[i];
        ee0 ee0Var = t0fVar.a;
        CheckBox checkBox = t0fVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = t0fVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            t0fVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            t0fVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ee0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(ee0Var, "scaleY", z ? 0.8875f : 1.0f));
            t0fVar.f.setDuration(200L);
            t0fVar.f.addListener(new tya((byte) 13, t0fVar, z));
            t0fVar.f.start();
        } else {
            ee0Var.setScaleX(z ? 0.8875f : 1.0f);
            ee0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        t0fVar.invalidate();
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
            t0f[] t0fVarArr = this.c;
            if (i2 >= t0fVarArr.length) {
                return;
            }
            tme tmeVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                t0f t0fVar = t0fVarArr[i2];
                int M = an.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                sk skVar = ume.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    tmeVar = new tme(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                t0fVar.setOutlineProvider(tmeVar);
            } else {
                t0fVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            t0fVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            t0fVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        t0f[] t0fVarArr = this.c;
        if (obj == null) {
            t0fVarArr[i2].setVisibility(8);
            t0fVarArr[i2].clearAnimation();
        } else {
            t0fVarArr[i2].setVisibility(0);
            t0fVarArr[i2].a(obj, obj2);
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
        int M = an.M(12.0f);
        int M2 = this.e ? an.M(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            t0f[] t0fVarArr = this.c;
            int measuredWidth = t0fVarArr[i5].getMeasuredWidth();
            t0f t0fVar = t0fVarArr[i5];
            t0fVar.layout(M, M2, M + measuredWidth, t0fVar.getMeasuredHeight() + M2);
            M = dd9.v(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(3.0f) + this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, an.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - an.M(wr1.i(this.d, 1, 3, 24));
        int i4 = M / this.d;
        boolean z = this.h;
        int M2 = (z == 0 || z == 2 || z == 3) ? an.M(180.0f) : i4;
        setMeasuredDimension(size, an.M(this.f ? 12.0f : 3.0f) + (this.e ? an.M(12.0f) : 0) + M2);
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

    @Override // ypd
    public final void updateColors() {
        try {
            this.s.setColor(fqd.v0(null, fqd.ui, false));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
