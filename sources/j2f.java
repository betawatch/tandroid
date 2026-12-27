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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class j2f extends FrameLayout implements hrd {
    public int a;
    public boolean b;
    public final i2f[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public j2f(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new i2f[i];
        final int i2 = 0;
        while (true) {
            i2f[] i2fVarArr = this.c;
            if (i2 >= i2fVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = w50.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(ord.v0(null, ord.ui, false));
                return;
            }
            final i2f i2fVar = new i2f(this, context);
            i2fVarArr[i2] = i2fVar;
            i2fVar.setClipToOutline(true);
            addView(i2fVar);
            i2fVar.setOnClickListener(new vf((Object) this, (Object) i2fVar, i2, (byte) 22));
            i2fVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: h2f
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return j2f.this.b(i2fVar.h, i3);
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
        i2f i2fVar = this.c[i];
        ee0 ee0Var = i2fVar.a;
        CheckBox checkBox = i2fVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = i2fVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            i2fVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            i2fVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ee0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(ee0Var, "scaleY", z ? 0.8875f : 1.0f));
            i2fVar.f.setDuration(200L);
            i2fVar.f.addListener(new sza((byte) 13, i2fVar, z));
            i2fVar.f.start();
        } else {
            ee0Var.setScaleX(z ? 0.8875f : 1.0f);
            ee0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        i2fVar.invalidate();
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
            i2f[] i2fVarArr = this.c;
            if (i2 >= i2fVarArr.length) {
                return;
            }
            ioe ioeVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                i2f i2fVar = i2fVarArr[i2];
                int M = an.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                sk skVar = joe.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    ioeVar = new ioe(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                i2fVar.setOutlineProvider(ioeVar);
            } else {
                i2fVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            i2fVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            i2fVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        i2f[] i2fVarArr = this.c;
        if (obj == null) {
            i2fVarArr[i2].setVisibility(8);
            i2fVarArr[i2].clearAnimation();
        } else {
            i2fVarArr[i2].setVisibility(0);
            i2fVarArr[i2].a(obj, obj2);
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
            i2f[] i2fVarArr = this.c;
            int measuredWidth = i2fVarArr[i5].getMeasuredWidth();
            i2f i2fVar = i2fVarArr[i5];
            i2fVar.layout(M, M2, M + measuredWidth, i2fVar.getMeasuredHeight() + M2);
            M = de9.v(3.0f, measuredWidth, M);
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
        int M = size - an.M(xr1.i(this.d, 1, 3, 24));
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

    @Override // hrd
    public final void updateColors() {
        try {
            this.s.setColor(ord.v0(null, ord.ui, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
