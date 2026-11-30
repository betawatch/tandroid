// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ax3 extends uw3 {
    public final pw3 b;
    public final zw3 c;
    public final u75 d;
    public final ww3 e;
    public final ex3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ lx3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax3(lx3 lx3Var, Context context) {
        super(context);
        this.s = lx3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        pw3 pw3Var = new pw3(context);
        this.b = pw3Var;
        zw3 zw3Var = new zw3(this);
        this.c = zw3Var;
        pw3Var.setAdapter(zw3Var);
        u75 u75Var = new u75(this.h);
        this.d = u75Var;
        pw3Var.setLayoutManager(u75Var);
        pw3Var.setClipToPadding(true);
        pw3Var.setVerticalScrollBarEnabled(false);
        u75Var.O = new cr1(this, (byte) 4);
        byte b = 23;
        pw3Var.setOnItemClickListener(new u(this, b));
        pw3Var.setOnScrollListener(new dp2(this, (byte) 7));
        lc3 lc3Var = new lc3();
        lc3Var.c = (short) 220;
        lc3Var.e = (short) 220;
        lc3Var.f = (short) 160;
        lc3Var.g = (short) 160;
        lc3Var.i = v43.g;
        pw3Var.setItemAnimator(lc3Var);
        addView(pw3Var, rwe.c(-1.0f, -1));
        int i = lx3.C1;
        ex3 ex3Var = new ex3(context, lx3Var.J0);
        this.f = ex3Var;
        ex3Var.x = new u82(this, b);
        addView(ex3Var, rwe.e(-1, -2, 48));
        ww3 ww3Var = new ww3(this, context, lx3Var.J0);
        this.e = ww3Var;
        addView(ww3Var, rwe.c(36.0f, -1));
    }

    @Override // uw3
    public final void a(int i) {
        this.a = i;
        this.b.g3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        zw3 zw3Var = this.c;
        if (!z) {
            zw3Var.D(null);
        }
        lx3 lx3Var = this.s;
        int i2 = lx3Var.m1;
        ex3 ex3Var = this.f;
        if (i2 >= 0) {
            ex3Var.s = true;
            ex3Var.e.setText("");
            ex3Var.s = false;
            dx3 dx3Var = ex3Var.h;
            if (dx3Var != null) {
                dx3Var.K1(lx3Var.m1);
                ex3Var.h.I1();
                if (ex3Var.h.getSelectedCategory() != null) {
                    zw3Var.I = ex3Var.h.getSelectedCategory().a;
                    xw3 xw3Var = zw3Var.N;
                    hl.r(xw3Var);
                    hl.d3(xw3Var);
                }
            }
        } else if (TextUtils.isEmpty(lx3Var.l1)) {
            ex3Var.b();
        } else {
            ex3Var.e.setText(lx3Var.l1);
            dx3 dx3Var2 = ex3Var.h;
            if (dx3Var2 != null) {
                dx3Var2.L1(null);
                ex3Var.h.J1();
            }
            hl.r(zw3Var.N);
            hl.d3(zw3Var.N);
        }
        ex3Var.a(i, lx3Var.t1);
        qu6.d0(lx3Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // uw3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            pw3 pw3Var = this.b;
            if (i >= pw3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = pw3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return b00.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // uw3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(hl.M(16.0f) + max);
        this.f.setTranslationY(hl.M(52.0f) + max);
        pw3 pw3Var = this.b;
        float height = pw3Var.getHeight() - pw3Var.getPaddingBottom();
        pw3Var.h3 = max + pw3Var.getPaddingTop();
        pw3Var.i3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = lx3.C1;
        lx3 lx3Var = this.s;
        int i4 = lx3Var.u0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(hl.M(16.0f));
        this.f.setTranslationY(hl.M(52.0f));
        this.b.setPadding(hl.M(5.0f), hl.M(102.0f), hl.M(5.0f), hl.M(lx3Var.s1 ? 0.0f : 40.0f) + hl.n);
        super.onMeasure(i, i2);
    }
}
