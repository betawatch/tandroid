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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class n3d extends FrameLayout implements kvb {
    public int a;
    public boolean b;
    public final m3d[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public n3d(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new m3d[i];
        final int i2 = 0;
        while (true) {
            m3d[] m3dVarArr = this.c;
            if (i2 >= m3dVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = f10.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(svb.x0(null, svb.Ai, false));
                return;
            }
            final m3d m3dVar = new m3d(this, context);
            m3dVarArr[i2] = m3dVar;
            m3dVar.setClipToOutline(true);
            addView(m3dVar);
            m3dVar.setOnClickListener(new oe((Object) this, (Object) m3dVar, i2, (byte) 22));
            m3dVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: l3d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return n3d.this.b(m3dVar.h, i3);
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
        m3d m3dVar = this.c[i];
        pc0 pc0Var = m3dVar.a;
        CheckBox checkBox = m3dVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = m3dVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            m3dVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            m3dVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(pc0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(pc0Var, "scaleY", z ? 0.8875f : 1.0f));
            m3dVar.f.setDuration(200L);
            m3dVar.f.addListener(new m8a((byte) 16, m3dVar, z));
            m3dVar.f.start();
        } else {
            pc0Var.setScaleX(z ? 0.8875f : 1.0f);
            pc0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        m3dVar.invalidate();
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
            m3d[] m3dVarArr = this.c;
            if (i2 >= m3dVarArr.length) {
                return;
            }
            vpc vpcVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                m3d m3dVar = m3dVarArr[i2];
                int M = ul.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                mj mjVar = wpc.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    vpcVar = new vpc(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                m3dVar.setOutlineProvider(vpcVar);
            } else {
                m3dVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            m3dVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            m3dVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        m3d[] m3dVarArr = this.c;
        if (obj == null) {
            m3dVarArr[i2].setVisibility(8);
            m3dVarArr[i2].clearAnimation();
        } else {
            m3dVarArr[i2].setVisibility(0);
            m3dVarArr[i2].a(obj, obj2);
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
        int M = ul.M(12.0f);
        int M2 = this.e ? ul.M(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            m3d[] m3dVarArr = this.c;
            int measuredWidth = m3dVarArr[i5].getMeasuredWidth();
            m3d m3dVar = m3dVarArr[i5];
            m3dVar.layout(M, M2, M + measuredWidth, m3dVar.getMeasuredHeight() + M2);
            M = to9.w(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), er8.B(3.0f, this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, ul.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - ul.M(iq1.j(this.d, 1, 3, 24));
        int i4 = M / this.d;
        boolean z = this.h;
        int M2 = (z == 0 || z == 2 || z == 3) ? ul.M(180.0f) : i4;
        setMeasuredDimension(size, ul.M(this.f ? 12.0f : 3.0f) + (this.e ? ul.M(12.0f) : 0) + M2);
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

    @Override // kvb
    public final void updateColors() {
        try {
            this.s.setColor(svb.x0(null, svb.Ai, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
