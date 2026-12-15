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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class r5d extends FrameLayout implements oxb {
    public int a;
    public boolean b;
    public final q5d[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public r5d(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new q5d[i];
        final int i2 = 0;
        while (true) {
            q5d[] q5dVarArr = this.c;
            if (i2 >= q5dVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = o40.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(vxb.v0(null, vxb.ui, false));
                return;
            }
            final q5d q5dVar = new q5d(this, context);
            q5dVarArr[i2] = q5dVar;
            q5dVar.setClipToOutline(true);
            addView(q5dVar);
            q5dVar.setOnClickListener(new ue((Object) this, (Object) q5dVar, i2, (byte) 22));
            q5dVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: p5d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return r5d.this.b(q5dVar.h, i3);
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
        q5d q5dVar = this.c[i];
        vc0 vc0Var = q5dVar.a;
        CheckBox checkBox = q5dVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = q5dVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            q5dVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            q5dVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(vc0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(vc0Var, "scaleY", z ? 0.8875f : 1.0f));
            q5dVar.f.setDuration(200L);
            q5dVar.f.addListener(new eaa((byte) 15, q5dVar, z));
            q5dVar.f.start();
        } else {
            vc0Var.setScaleX(z ? 0.8875f : 1.0f);
            vc0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        q5dVar.invalidate();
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
            q5d[] q5dVarArr = this.c;
            if (i2 >= q5dVarArr.length) {
                return;
            }
            yrc yrcVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                q5d q5dVar = q5dVarArr[i2];
                int M = bm.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                sj sjVar = zrc.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    yrcVar = new yrc(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                q5dVar.setOutlineProvider(yrcVar);
            } else {
                q5dVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            q5dVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            q5dVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        q5d[] q5dVarArr = this.c;
        if (obj == null) {
            q5dVarArr[i2].setVisibility(8);
            q5dVarArr[i2].clearAnimation();
        } else {
            q5dVarArr[i2].setVisibility(0);
            q5dVarArr[i2].a(obj, obj2);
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
            q5d[] q5dVarArr = this.c;
            int measuredWidth = q5dVarArr[i5].getMeasuredWidth();
            q5d q5dVar = q5dVarArr[i5];
            q5dVar.layout(M, M2, M + measuredWidth, q5dVar.getMeasuredHeight() + M2);
            M = ms9.v(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(3.0f) + this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, bm.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - bm.M(ds1.l(this.d, 1, 3, 24));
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

    @Override // oxb
    public final void updateColors() {
        try {
            this.s.setColor(vxb.v0(null, vxb.ui, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
