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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class i4g extends FrameLayout implements tue {
    public int a;
    public boolean b;
    public final h4g[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public i4g(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new h4g[i];
        final int i2 = 0;
        while (true) {
            h4g[] h4gVarArr = this.c;
            if (i2 >= h4gVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = c50.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(ave.v0(null, ave.ui, false));
                return;
            }
            final h4g h4gVar = new h4g(this, context);
            h4gVarArr[i2] = h4gVar;
            h4gVar.setClipToOutline(true);
            addView(h4gVar);
            h4gVar.setOnClickListener(new ag((Object) this, (Object) h4gVar, i2, (byte) 22));
            h4gVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: g4g
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return i4g.this.b(h4gVar.h, i3);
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
        h4g h4gVar = this.c[i];
        jd0 jd0Var = h4gVar.a;
        CheckBox checkBox = h4gVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = h4gVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            h4gVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            h4gVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(jd0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(jd0Var, "scaleY", z ? 0.8875f : 1.0f));
            h4gVar.f.setDuration(200L);
            h4gVar.f.addListener(new gka(h4gVar, z, (byte) 13));
            h4gVar.f.start();
        } else {
            jd0Var.setScaleX(z ? 0.8875f : 1.0f);
            jd0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        h4gVar.invalidate();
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
            h4g[] h4gVarArr = this.c;
            if (i2 >= h4gVarArr.length) {
                return;
            }
            xqf xqfVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                h4g h4gVar = h4gVarArr[i2];
                int M = pm.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                jk jkVar = yqf.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    xqfVar = new xqf(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                h4gVar.setOutlineProvider(xqfVar);
            } else {
                h4gVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            h4gVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            h4gVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        h4g[] h4gVarArr = this.c;
        if (obj == null) {
            h4gVarArr[i2].setVisibility(8);
            h4gVarArr[i2].clearAnimation();
        } else {
            h4gVarArr[i2].setVisibility(0);
            h4gVarArr[i2].a(obj, obj2);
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
        int M = pm.M(12.0f);
        int M2 = this.e ? pm.M(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            h4g[] h4gVarArr = this.c;
            int measuredWidth = h4gVarArr[i5].getMeasuredWidth();
            h4g h4gVar = h4gVarArr[i5];
            h4gVar.layout(M, M2, M + measuredWidth, h4gVar.getMeasuredHeight() + M2);
            M = dd8.v(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(3.0f) + this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, pm.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - pm.M(vp1.i(this.d, 1, 3, 24));
        int i4 = M / this.d;
        boolean z = this.h;
        int M2 = (z == 0 || z == 2 || z == 3) ? pm.M(180.0f) : i4;
        setMeasuredDimension(size, pm.M(this.f ? 12.0f : 3.0f) + (this.e ? pm.M(12.0f) : 0) + M2);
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

    @Override // tue
    public final void updateColors() {
        try {
            this.s.setColor(ave.v0(null, ave.ui, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
