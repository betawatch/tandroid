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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class shd extends FrameLayout implements w6c {
    public int a;
    public boolean b;
    public final rhd[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public shd(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new rhd[i];
        final int i2 = 0;
        while (true) {
            rhd[] rhdVarArr = this.c;
            if (i2 >= rhdVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = y50.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(d7c.v0(null, d7c.ui, false));
                return;
            }
            final rhd rhdVar = new rhd(this, context);
            rhdVarArr[i2] = rhdVar;
            rhdVar.setClipToOutline(true);
            addView(rhdVar);
            rhdVar.setOnClickListener(new wf((Object) this, (Object) rhdVar, i2, (byte) 22));
            rhdVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: qhd
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return shd.this.b(rhdVar.h, i3);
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
        rhd rhdVar = this.c[i];
        ge0 ge0Var = rhdVar.a;
        CheckBox checkBox = rhdVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = rhdVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            rhdVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            rhdVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ge0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(ge0Var, "scaleY", z ? 0.8875f : 1.0f));
            rhdVar.f.setDuration(200L);
            rhdVar.f.addListener(new kta((byte) 14, rhdVar, z));
            rhdVar.f.start();
        } else {
            ge0Var.setScaleX(z ? 0.8875f : 1.0f);
            ge0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        rhdVar.invalidate();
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
            rhd[] rhdVarArr = this.c;
            if (i2 >= rhdVarArr.length) {
                return;
            }
            r3d r3dVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                rhd rhdVar = rhdVarArr[i2];
                int M = cn.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                tk tkVar = s3d.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    r3dVar = new r3d(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                rhdVar.setOutlineProvider(r3dVar);
            } else {
                rhdVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            rhdVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            rhdVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        rhd[] rhdVarArr = this.c;
        if (obj == null) {
            rhdVarArr[i2].setVisibility(8);
            rhdVarArr[i2].clearAnimation();
        } else {
            rhdVarArr[i2].setVisibility(0);
            rhdVarArr[i2].a(obj, obj2);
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
        int M = cn.M(12.0f);
        int M2 = this.e ? cn.M(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            rhd[] rhdVarArr = this.c;
            int measuredWidth = rhdVarArr[i5].getMeasuredWidth();
            rhd rhdVar = rhdVarArr[i5];
            rhdVar.layout(M, M2, M + measuredWidth, rhdVar.getMeasuredHeight() + M2);
            M = hd9.v(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(3.0f) + this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, cn.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - cn.M(bs1.i(this.d, 1, 3, 24));
        int i4 = M / this.d;
        boolean z = this.h;
        int M2 = (z == 0 || z == 2 || z == 3) ? cn.M(180.0f) : i4;
        setMeasuredDimension(size, cn.M(this.f ? 12.0f : 3.0f) + (this.e ? cn.M(12.0f) : 0) + M2);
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

    @Override // w6c
    public final void updateColors() {
        try {
            this.s.setColor(d7c.v0(null, d7c.ui, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
