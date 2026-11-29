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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class jyc extends FrameLayout implements tqb {
    public int a;
    public boolean b;
    public final iyc[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public jyc(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new iyc[i];
        final int i2 = 0;
        while (true) {
            iyc[] iycVarArr = this.c;
            if (i2 >= iycVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = b10.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(brb.w0(null, brb.Ci, false));
                return;
            }
            final iyc iycVar = new iyc(this, context);
            iycVarArr[i2] = iycVar;
            iycVar.setClipToOutline(true);
            addView(iycVar);
            iycVar.setOnClickListener(new af((Object) this, (Object) iycVar, i2, (byte) 21));
            iycVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: hyc
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return jyc.this.b(iycVar.h, i3);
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
        iyc iycVar = this.c[i];
        mc0 mc0Var = iycVar.a;
        CheckBox checkBox = iycVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = iycVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            iycVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            iycVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(mc0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(mc0Var, "scaleY", z ? 0.8875f : 1.0f));
            iycVar.f.setDuration(200L);
            iycVar.f.addListener(new b4a((byte) 16, iycVar, z));
            iycVar.f.start();
        } else {
            mc0Var.setScaleX(z ? 0.8875f : 1.0f);
            mc0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        iycVar.invalidate();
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
            iyc[] iycVarArr = this.c;
            if (i2 >= iycVarArr.length) {
                return;
            }
            alc alcVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                iyc iycVar = iycVarArr[i2];
                int L = hm.L(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                yj yjVar = blc.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    alcVar = new alc(L, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                iycVar.setOutlineProvider(alcVar);
            } else {
                iycVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            iycVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            iycVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        iyc[] iycVarArr = this.c;
        if (obj == null) {
            iycVarArr[i2].setVisibility(8);
            iycVarArr[i2].clearAnimation();
        } else {
            iycVarArr[i2].setVisibility(0);
            iycVarArr[i2].a(obj, obj2);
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
        int L = hm.L(12.0f);
        int L2 = this.e ? hm.L(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            iyc[] iycVarArr = this.c;
            int measuredWidth = iycVarArr[i5].getMeasuredWidth();
            iyc iycVar = iycVarArr[i5];
            iycVar.layout(L, L2, L + measuredWidth, iycVar.getMeasuredHeight() + L2);
            L = mk9.w(3.0f, measuredWidth, L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), um8.E(3.0f, this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, hm.L(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int L = size - hm.L(bq1.h(this.d, 1, 3, 24));
        int i4 = L / this.d;
        boolean z = this.h;
        int L2 = (z == 0 || z == 2 || z == 3) ? hm.L(180.0f) : i4;
        setMeasuredDimension(size, hm.L(this.f ? 12.0f : 3.0f) + (this.e ? hm.L(12.0f) : 0) + L2);
        while (true) {
            byte b = this.d;
            if (i3 >= b) {
                return;
            }
            this.c[i3].measure(View.MeasureSpec.makeMeasureSpec(i3 == b + (-1) ? L : i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(L2, TLObject.FLAG_30));
            L -= i4;
            i3++;
        }
    }

    public void setSize(int i) {
        if (this.a != i) {
            this.a = i;
            requestLayout();
        }
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.s.setColor(brb.w0(null, brb.Ci, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
