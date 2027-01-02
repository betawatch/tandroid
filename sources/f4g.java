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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class f4g extends FrameLayout implements xue {
    public int a;
    public boolean b;
    public final e4g[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public f4g(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new e4g[i];
        final int i2 = 0;
        while (true) {
            e4g[] e4gVarArr = this.c;
            if (i2 >= e4gVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = b50.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(eve.v0(null, eve.ui, false));
                return;
            }
            final e4g e4gVar = new e4g(this, context);
            e4gVarArr[i2] = e4gVar;
            e4gVar.setClipToOutline(true);
            addView(e4gVar);
            e4gVar.setOnClickListener(new ag((Object) this, (Object) e4gVar, i2, (byte) 22));
            e4gVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: d4g
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return f4g.this.b(e4gVar.h, i3);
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
        e4g e4gVar = this.c[i];
        id0 id0Var = e4gVar.a;
        CheckBox checkBox = e4gVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = e4gVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            e4gVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            e4gVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(id0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(id0Var, "scaleY", z ? 0.8875f : 1.0f));
            e4gVar.f.setDuration(200L);
            e4gVar.f.addListener(new qfa(e4gVar, z, (byte) 13));
            e4gVar.f.start();
        } else {
            id0Var.setScaleX(z ? 0.8875f : 1.0f);
            id0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        e4gVar.invalidate();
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
            e4g[] e4gVarArr = this.c;
            if (i2 >= e4gVarArr.length) {
                return;
            }
            wqf wqfVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                e4g e4gVar = e4gVarArr[i2];
                int M = pm.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                jk jkVar = xqf.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    wqfVar = new wqf(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                e4gVar.setOutlineProvider(wqfVar);
            } else {
                e4gVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            e4gVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            e4gVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        e4g[] e4gVarArr = this.c;
        if (obj == null) {
            e4gVarArr[i2].setVisibility(8);
            e4gVarArr[i2].clearAnimation();
        } else {
            e4gVarArr[i2].setVisibility(0);
            e4gVarArr[i2].a(obj, obj2);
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
            e4g[] e4gVarArr = this.c;
            int measuredWidth = e4gVarArr[i5].getMeasuredWidth();
            e4g e4gVar = e4gVarArr[i5];
            e4gVar.layout(M, M2, M + measuredWidth, e4gVar.getMeasuredHeight() + M2);
            M = s98.u(3.0f, measuredWidth, M);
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
        int M = size - pm.M(op1.i(this.d, 1, 3, 24));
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

    @Override // xue
    public final void updateColors() {
        try {
            this.s.setColor(eve.v0(null, eve.ui, false));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
