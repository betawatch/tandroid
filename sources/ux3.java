// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ux3 extends px3 {
    public final jx3 b;
    public final tx3 c;
    public final m75 d;
    public final rx3 e;
    public final yx3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ fy3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux3(fy3 fy3Var, Context context) {
        super(context);
        this.s = fy3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        jx3 jx3Var = new jx3(context);
        this.b = jx3Var;
        tx3 tx3Var = new tx3(this);
        this.c = tx3Var;
        jx3Var.setAdapter(tx3Var);
        m75 m75Var = new m75(this.h);
        this.d = m75Var;
        jx3Var.setLayoutManager(m75Var);
        jx3Var.setClipToPadding(true);
        jx3Var.setVerticalScrollBarEnabled(false);
        m75Var.O = new as1(this, (byte) 4);
        jx3Var.setOnItemClickListener(new u(this, (byte) 24));
        jx3Var.setOnScrollListener(new wp2(this, (byte) 8));
        hd3 hd3Var = new hd3();
        hd3Var.c = (short) 220;
        hd3Var.e = (short) 220;
        hd3Var.f = (short) 160;
        hd3Var.g = (short) 160;
        hd3Var.i = r53.g;
        jx3Var.setItemAnimator(hd3Var);
        addView(jx3Var, dve.c(-1.0f, -1));
        int i = fy3.C1;
        yx3 yx3Var = new yx3(context, fy3Var.J0);
        this.f = yx3Var;
        yx3Var.x = new q92(this, (byte) 23);
        addView(yx3Var, dve.e(-1, -2, 48));
        rx3 rx3Var = new rx3(this, context, fy3Var.J0);
        this.e = rx3Var;
        addView(rx3Var, dve.c(36.0f, -1));
    }

    @Override // px3
    public final void a(int i) {
        this.a = i;
        this.b.g3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        tx3 tx3Var = this.c;
        if (!z) {
            tx3Var.D(null);
        }
        fy3 fy3Var = this.s;
        int i2 = fy3Var.m1;
        yx3 yx3Var = this.f;
        if (i2 >= 0) {
            yx3Var.s = true;
            yx3Var.e.setText("");
            yx3Var.s = false;
            xx3 xx3Var = yx3Var.h;
            if (xx3Var != null) {
                xx3Var.J1(fy3Var.m1);
                yx3Var.h.H1();
                if (yx3Var.h.getSelectedCategory() != null) {
                    tx3Var.I = yx3Var.h.getSelectedCategory().a;
                    zw3 zw3Var = tx3Var.N;
                    hm.r(zw3Var);
                    hm.c3(zw3Var);
                }
            }
        } else if (TextUtils.isEmpty(fy3Var.l1)) {
            yx3Var.b();
        } else {
            yx3Var.e.setText(fy3Var.l1);
            xx3 xx3Var2 = yx3Var.h;
            if (xx3Var2 != null) {
                xx3Var2.K1(null);
                yx3Var.h.I1();
            }
            hm.r(tx3Var.N);
            hm.c3(tx3Var.N);
        }
        yx3Var.a(i, fy3Var.t1);
        iu6.d0(fy3Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // px3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            jx3 jx3Var = this.b;
            if (i >= jx3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = jx3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return b10.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // px3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(hm.L(16.0f) + max);
        this.f.setTranslationY(hm.L(52.0f) + max);
        jx3 jx3Var = this.b;
        float height = jx3Var.getHeight() - jx3Var.getPaddingBottom();
        jx3Var.h3 = max + jx3Var.getPaddingTop();
        jx3Var.i3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = fy3.C1;
        fy3 fy3Var = this.s;
        int i4 = fy3Var.u0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(hm.L(16.0f));
        this.f.setTranslationY(hm.L(52.0f));
        this.b.setPadding(hm.L(5.0f), hm.L(102.0f), hm.L(5.0f), hm.L(fy3Var.s1 ? 0.0f : 40.0f) + hm.n);
        super.onMeasure(i, i2);
    }
}
