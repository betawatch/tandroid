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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class v0d extends FrameLayout implements xsb {
    public int a;
    public boolean b;
    public final u0d[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public v0d(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new u0d[i];
        final int i2 = 0;
        while (true) {
            u0d[] u0dVarArr = this.c;
            if (i2 >= u0dVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = m00.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(etb.w0(null, etb.Ci, false));
                return;
            }
            final u0d u0dVar = new u0d(this, context);
            u0dVarArr[i2] = u0dVar;
            u0dVar.setClipToOutline(true);
            addView(u0dVar);
            u0dVar.setOnClickListener(new zd((Object) this, (Object) u0dVar, i2, (byte) 22));
            u0dVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: t0d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return v0d.this.b(u0dVar.h, i3);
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
        u0d u0dVar = this.c[i];
        wb0 wb0Var = u0dVar.a;
        CheckBox checkBox = u0dVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = u0dVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            u0dVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            u0dVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(wb0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(wb0Var, "scaleY", z ? 0.8875f : 1.0f));
            u0dVar.f.setDuration(200L);
            u0dVar.f.addListener(new d6a((byte) 16, u0dVar, z));
            u0dVar.f.start();
        } else {
            wb0Var.setScaleX(z ? 0.8875f : 1.0f);
            wb0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        u0dVar.invalidate();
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
            u0d[] u0dVarArr = this.c;
            if (i2 >= u0dVarArr.length) {
                return;
            }
            enc encVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                u0d u0dVar = u0dVarArr[i2];
                int M = gl.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                xi xiVar = fnc.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    encVar = new enc(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                u0dVar.setOutlineProvider(encVar);
            } else {
                u0dVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            u0dVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            u0dVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        u0d[] u0dVarArr = this.c;
        if (obj == null) {
            u0dVarArr[i2].setVisibility(8);
            u0dVarArr[i2].clearAnimation();
        } else {
            u0dVarArr[i2].setVisibility(0);
            u0dVarArr[i2].a(obj, obj2);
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
            u0d[] u0dVarArr = this.c;
            int measuredWidth = u0dVarArr[i5].getMeasuredWidth();
            u0d u0dVar = u0dVarArr[i5];
            u0dVar.layout(M, M2, M + measuredWidth, u0dVar.getMeasuredHeight() + M2);
            M = nm9.v(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), zo8.E(3.0f, this.a, TLObject.FLAG_30));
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

    @Override // xsb
    public final void updateColors() {
        try {
            this.s.setColor(etb.w0(null, etb.Ci, false));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
