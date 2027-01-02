// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hx3 extends cx3 {
    public final xw3 b;
    public final gx3 c;
    public final z85 d;
    public final ex3 e;
    public final lx3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ sx3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx3(sx3 sx3Var, Context context) {
        super(context);
        this.s = sx3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        xw3 xw3Var = new xw3(context);
        this.b = xw3Var;
        gx3 gx3Var = new gx3(this);
        this.c = gx3Var;
        xw3Var.setAdapter(gx3Var);
        z85 z85Var = new z85(this.h);
        this.d = z85Var;
        xw3Var.setLayoutManager(z85Var);
        xw3Var.setClipToPadding(true);
        xw3Var.setVerticalScrollBarEnabled(false);
        z85Var.O = new rv(this, (byte) 6);
        xw3Var.setOnItemClickListener(new t(this, (byte) 24));
        xw3Var.setOnScrollListener(new un2(this, (byte) 9));
        wb3 wb3Var = new wb3();
        wb3Var.c = (short) 220;
        wb3Var.e = (short) 220;
        wb3Var.f = (short) 160;
        wb3Var.g = (short) 160;
        wb3Var.i = q33.g;
        xw3Var.setItemAnimator(wb3Var);
        addView(xw3Var, f2i.c(-1.0f, -1));
        int i = sx3.B1;
        lx3 lx3Var = new lx3(context, sx3Var.K0);
        this.f = lx3Var;
        lx3Var.x = new i82(this, (byte) 23);
        addView(lx3Var, f2i.e(-1, -2, 48));
        ex3 ex3Var = new ex3(this, context, sx3Var.K0);
        this.e = ex3Var;
        addView(ex3Var, f2i.c(36.0f, -1));
    }

    @Override // cx3
    public final void a(int i) {
        this.a = i;
        this.b.j3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        gx3 gx3Var = this.c;
        if (!z) {
            gx3Var.D(null);
        }
        sx3 sx3Var = this.s;
        int i2 = sx3Var.l1;
        lx3 lx3Var = this.f;
        if (i2 >= 0) {
            lx3Var.s = true;
            lx3Var.e.setText("");
            lx3Var.s = false;
            kx3 kx3Var = lx3Var.h;
            if (kx3Var != null) {
                kx3Var.Q1(sx3Var.l1);
                lx3Var.h.O1();
                if (lx3Var.h.getSelectedCategory() != null) {
                    gx3Var.L = lx3Var.h.getSelectedCategory().a;
                    mw3 mw3Var = gx3Var.Q;
                    pm.r(mw3Var);
                    pm.h3(mw3Var);
                }
            }
        } else if (TextUtils.isEmpty(sx3Var.k1)) {
            lx3Var.b();
        } else {
            lx3Var.e.setText(sx3Var.k1);
            kx3 kx3Var2 = lx3Var.h;
            if (kx3Var2 != null) {
                kx3Var2.R1(null);
                lx3Var.h.P1();
            }
            pm.r(gx3Var.Q);
            pm.h3(gx3Var.Q);
        }
        lx3Var.a(i, sx3Var.s1);
        ut6.e0(sx3Var.a).E(i == 0 ? 5 : 0);
    }

    @Override // cx3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            xw3 xw3Var = this.b;
            if (i >= xw3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = xw3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return b50.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // cx3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(pm.M(16.0f) + max);
        this.f.setTranslationY(pm.M(52.0f) + max);
        xw3 xw3Var = this.b;
        float height = xw3Var.getHeight() - xw3Var.getPaddingBottom();
        xw3Var.k3 = max + xw3Var.getPaddingTop();
        xw3Var.l3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = sx3.B1;
        sx3 sx3Var = this.s;
        int i4 = sx3Var.v0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(pm.M(16.0f));
        this.f.setTranslationY(pm.M(52.0f));
        this.b.setPadding(pm.M(5.0f), pm.M(102.0f), pm.M(5.0f), pm.M(sx3Var.r1 ? 0.0f : 40.0f) + pm.n);
        super.onMeasure(i, i2);
    }
}
