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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class usf extends FrameLayout implements tie {
    public int a;
    public boolean b;
    public final tsf[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public usf(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new tsf[i];
        final int i2 = 0;
        while (true) {
            tsf[] tsfVarArr = this.c;
            if (i2 >= tsfVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = h50.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(aje.v0(null, aje.ui, false));
                return;
            }
            final tsf tsfVar = new tsf(this, context);
            tsfVarArr[i2] = tsfVar;
            tsfVar.setClipToOutline(true);
            addView(tsfVar);
            tsfVar.setOnClickListener(new yf((Object) this, (Object) tsfVar, i2, (byte) 22));
            tsfVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: ssf
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return usf.this.b(tsfVar.h, i3);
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
        tsf tsfVar = this.c[i];
        od0 od0Var = tsfVar.a;
        CheckBox checkBox = tsfVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = tsfVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            tsfVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            tsfVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(od0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(od0Var, "scaleY", z ? 0.8875f : 1.0f));
            tsfVar.f.setDuration(200L);
            tsfVar.f.addListener(new bpa(tsfVar, z, (byte) 13));
            tsfVar.f.start();
        } else {
            od0Var.setScaleX(z ? 0.8875f : 1.0f);
            od0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        tsfVar.invalidate();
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
            tsf[] tsfVarArr = this.c;
            if (i2 >= tsfVarArr.length) {
                return;
            }
            wef wefVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                tsf tsfVar = tsfVarArr[i2];
                int M = nm.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                hk hkVar = xef.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    wefVar = new wef(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                tsfVar.setOutlineProvider(wefVar);
            } else {
                tsfVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            tsfVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            tsfVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        tsf[] tsfVarArr = this.c;
        if (obj == null) {
            tsfVarArr[i2].setVisibility(8);
            tsfVarArr[i2].clearAnimation();
        } else {
            tsfVarArr[i2].setVisibility(0);
            tsfVarArr[i2].a(obj, obj2);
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
        int M = nm.M(12.0f);
        int M2 = this.e ? nm.M(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            tsf[] tsfVarArr = this.c;
            int measuredWidth = tsfVarArr[i5].getMeasuredWidth();
            tsf tsfVar = tsfVarArr[i5];
            tsfVar.layout(M, M2, M + measuredWidth, tsfVar.getMeasuredHeight() + M2);
            M = g59.v(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(3.0f) + this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, nm.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - nm.M(mq1.i(this.d, 1, 3, 24));
        int i4 = M / this.d;
        boolean z = this.h;
        int M2 = (z == 0 || z == 2 || z == 3) ? nm.M(180.0f) : i4;
        setMeasuredDimension(size, nm.M(this.f ? 12.0f : 3.0f) + (this.e ? nm.M(12.0f) : 0) + M2);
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

    @Override // tie
    public final void updateColors() {
        try {
            this.s.setColor(aje.v0(null, aje.ui, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
