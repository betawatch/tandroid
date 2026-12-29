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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class owf extends FrameLayout implements rle {
    public int a;
    public boolean b;
    public final nwf[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public owf(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new nwf[i];
        final int i2 = 0;
        while (true) {
            nwf[] nwfVarArr = this.c;
            if (i2 >= nwfVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = h50.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(yle.v0(null, yle.ui, false));
                return;
            }
            final nwf nwfVar = new nwf(this, context);
            nwfVarArr[i2] = nwfVar;
            nwfVar.setClipToOutline(true);
            addView(nwfVar);
            nwfVar.setOnClickListener(new yf((Object) this, (Object) nwfVar, i2, (byte) 22));
            nwfVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: mwf
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return owf.this.b(nwfVar.h, i3);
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
        nwf nwfVar = this.c[i];
        od0 od0Var = nwfVar.a;
        CheckBox checkBox = nwfVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = nwfVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            nwfVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            nwfVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(od0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(od0Var, "scaleY", z ? 0.8875f : 1.0f));
            nwfVar.f.setDuration(200L);
            nwfVar.f.addListener(new uqa(nwfVar, z, (byte) 13));
            nwfVar.f.start();
        } else {
            od0Var.setScaleX(z ? 0.8875f : 1.0f);
            od0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        nwfVar.invalidate();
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
            nwf[] nwfVarArr = this.c;
            if (i2 >= nwfVarArr.length) {
                return;
            }
            tif tifVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                nwf nwfVar = nwfVarArr[i2];
                int M = nm.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                hk hkVar = uif.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    tifVar = new tif(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                nwfVar.setOutlineProvider(tifVar);
            } else {
                nwfVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            nwfVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            nwfVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        nwf[] nwfVarArr = this.c;
        if (obj == null) {
            nwfVarArr[i2].setVisibility(8);
            nwfVarArr[i2].clearAnimation();
        } else {
            nwfVarArr[i2].setVisibility(0);
            nwfVarArr[i2].a(obj, obj2);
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
            nwf[] nwfVarArr = this.c;
            int measuredWidth = nwfVarArr[i5].getMeasuredWidth();
            nwf nwfVar = nwfVarArr[i5];
            nwfVar.layout(M, M2, M + measuredWidth, nwfVar.getMeasuredHeight() + M2);
            M = y69.v(3.0f, measuredWidth, M);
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
        int M = size - nm.M(oq1.i(this.d, 1, 3, 24));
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

    @Override // rle
    public final void updateColors() {
        try {
            this.s.setColor(yle.v0(null, yle.ui, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
