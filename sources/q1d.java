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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class q1d extends FrameLayout implements ptb {
    public int a;
    public boolean b;
    public final p1d[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public q1d(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new p1d[i];
        final int i2 = 0;
        while (true) {
            p1d[] p1dVarArr = this.c;
            if (i2 >= p1dVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = a10.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(wtb.w0(null, wtb.Ci, false));
                return;
            }
            final p1d p1dVar = new p1d(this, context);
            p1dVarArr[i2] = p1dVar;
            p1dVar.setClipToOutline(true);
            addView(p1dVar);
            p1dVar.setOnClickListener(new ie((Object) this, (Object) p1dVar, i2, (byte) 22));
            p1dVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: o1d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return q1d.this.b(p1dVar.h, i3);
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
        p1d p1dVar = this.c[i];
        kc0 kc0Var = p1dVar.a;
        CheckBox checkBox = p1dVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = p1dVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            p1dVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            p1dVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(kc0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(kc0Var, "scaleY", z ? 0.8875f : 1.0f));
            p1dVar.f.setDuration(200L);
            p1dVar.f.addListener(new t6a((byte) 16, p1dVar, z));
            p1dVar.f.start();
        } else {
            kc0Var.setScaleX(z ? 0.8875f : 1.0f);
            kc0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        p1dVar.invalidate();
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
            p1d[] p1dVarArr = this.c;
            if (i2 >= p1dVarArr.length) {
                return;
            }
            znc zncVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                p1d p1dVar = p1dVarArr[i2];
                int M = pl.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                gj gjVar = aoc.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    zncVar = new znc(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                p1dVar.setOutlineProvider(zncVar);
            } else {
                p1dVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            p1dVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            p1dVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        p1d[] p1dVarArr = this.c;
        if (obj == null) {
            p1dVarArr[i2].setVisibility(8);
            p1dVarArr[i2].clearAnimation();
        } else {
            p1dVarArr[i2].setVisibility(0);
            p1dVarArr[i2].a(obj, obj2);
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
        int M = pl.M(12.0f);
        int M2 = this.e ? pl.M(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            p1d[] p1dVarArr = this.c;
            int measuredWidth = p1dVarArr[i5].getMeasuredWidth();
            p1d p1dVar = p1dVarArr[i5];
            p1dVar.layout(M, M2, M + measuredWidth, p1dVar.getMeasuredHeight() + M2);
            M = ep9.v(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), op8.E(3.0f, this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, pl.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - pl.M(dq1.i(this.d, 1, 3, 24));
        int i4 = M / this.d;
        boolean z = this.h;
        int M2 = (z == 0 || z == 2 || z == 3) ? pl.M(180.0f) : i4;
        setMeasuredDimension(size, pl.M(this.f ? 12.0f : 3.0f) + (this.e ? pl.M(12.0f) : 0) + M2);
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

    @Override // ptb
    public final void updateColors() {
        try {
            this.s.setColor(wtb.w0(null, wtb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
