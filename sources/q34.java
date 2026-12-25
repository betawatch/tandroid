// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q34 extends l34 {
    public final f34 b;
    public final p34 c;
    public final wh5 d;
    public final n34 e;
    public final u34 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ b44 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q34(b44 b44Var, Context context) {
        super(context);
        this.s = b44Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        f34 f34Var = new f34(context);
        this.b = f34Var;
        p34 p34Var = new p34(this);
        this.c = p34Var;
        f34Var.setAdapter(p34Var);
        wh5 wh5Var = new wh5(this.h);
        this.d = wh5Var;
        f34Var.setLayoutManager(wh5Var);
        f34Var.setClipToPadding(true);
        f34Var.setVerticalScrollBarEnabled(false);
        wh5Var.O = new vt0(this, (byte) 5);
        f34Var.setOnItemClickListener(new t(this, (byte) 24));
        f34Var.setOnScrollListener(new zs2(this, (byte) 9));
        rh3 rh3Var = new rh3();
        rh3Var.c = (short) 220;
        rh3Var.e = (short) 220;
        rh3Var.f = (short) 160;
        rh3Var.g = (short) 160;
        rh3Var.i = k93.g;
        f34Var.setItemAnimator(rh3Var);
        addView(f34Var, eff.c(-1.0f, -1));
        int i = b44.B1;
        u34 u34Var = new u34(context, b44Var.K0);
        this.f = u34Var;
        u34Var.x = new nc2(this, (byte) 23);
        addView(u34Var, eff.e(-1, -2, 48));
        n34 n34Var = new n34(this, context, b44Var.K0);
        this.e = n34Var;
        addView(n34Var, eff.c(36.0f, -1));
    }

    @Override // l34
    public final void a(int i) {
        this.a = i;
        this.b.j3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        p34 p34Var = this.c;
        if (!z) {
            p34Var.D(null);
        }
        b44 b44Var = this.s;
        int i2 = b44Var.l1;
        u34 u34Var = this.f;
        if (i2 >= 0) {
            u34Var.s = true;
            u34Var.e.setText("");
            u34Var.s = false;
            t34 t34Var = u34Var.h;
            if (t34Var != null) {
                t34Var.Q1(b44Var.l1);
                u34Var.h.O1();
                if (u34Var.h.getSelectedCategory() != null) {
                    p34Var.L = u34Var.h.getSelectedCategory().a;
                    b24 b24Var = p34Var.Q;
                    cn.r(b24Var);
                    cn.g3(b24Var);
                }
            }
        } else if (TextUtils.isEmpty(b44Var.k1)) {
            u34Var.b();
        } else {
            u34Var.e.setText(b44Var.k1);
            t34 t34Var2 = u34Var.h;
            if (t34Var2 != null) {
                t34Var2.R1(null);
                u34Var.h.P1();
            }
            cn.r(p34Var.Q);
            cn.g3(p34Var.Q);
        }
        u34Var.a(i, b44Var.s1);
        i57.e0(b44Var.a).E(i == 0 ? 5 : 0);
    }

    @Override // l34
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            f34 f34Var = this.b;
            if (i >= f34Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = f34Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return y50.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // l34
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(cn.M(16.0f) + max);
        this.f.setTranslationY(cn.M(52.0f) + max);
        f34 f34Var = this.b;
        float height = f34Var.getHeight() - f34Var.getPaddingBottom();
        f34Var.k3 = max + f34Var.getPaddingTop();
        f34Var.l3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = b44.B1;
        b44 b44Var = this.s;
        int i4 = b44Var.v0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(cn.M(16.0f));
        this.f.setTranslationY(cn.M(52.0f));
        this.b.setPadding(cn.M(5.0f), cn.M(102.0f), cn.M(5.0f), cn.M(b44Var.r1 ? 0.0f : 40.0f) + cn.n);
        super.onMeasure(i, i2);
    }
}
