// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uy3 extends py3 {
    public final ky3 b;
    public final ty3 c;
    public final va5 d;
    public final ry3 e;
    public final yy3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ fz3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy3(fz3 fz3Var, Context context) {
        super(context);
        this.s = fz3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        ky3 ky3Var = new ky3(context);
        this.b = ky3Var;
        ty3 ty3Var = new ty3(this);
        this.c = ty3Var;
        ky3Var.setAdapter(ty3Var);
        va5 va5Var = new va5(this.h);
        this.d = va5Var;
        ky3Var.setLayoutManager(va5Var);
        ky3Var.setClipToPadding(true);
        ky3Var.setVerticalScrollBarEnabled(false);
        va5Var.O = new rv(this, (byte) 6);
        ky3Var.setOnItemClickListener(new t(this, (byte) 24));
        ky3Var.setOnScrollListener(new qo2(this, (byte) 9));
        ad3 ad3Var = new ad3();
        ad3Var.c = (short) 220;
        ad3Var.e = (short) 220;
        ad3Var.f = (short) 160;
        ad3Var.g = (short) 160;
        ad3Var.i = t43.g;
        ky3Var.setItemAnimator(ad3Var);
        addView(ky3Var, g2i.c(-1.0f, -1));
        int i = fz3.B1;
        yy3 yy3Var = new yy3(context, fz3Var.K0);
        this.f = yy3Var;
        yy3Var.x = new z82(this, (byte) 23);
        addView(yy3Var, g2i.e(-1, -2, 48));
        ry3 ry3Var = new ry3(this, context, fz3Var.K0);
        this.e = ry3Var;
        addView(ry3Var, g2i.c(36.0f, -1));
    }

    @Override // py3
    public final void a(int i) {
        this.a = i;
        this.b.j3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        ty3 ty3Var = this.c;
        if (!z) {
            ty3Var.D(null);
        }
        fz3 fz3Var = this.s;
        int i2 = fz3Var.l1;
        yy3 yy3Var = this.f;
        if (i2 >= 0) {
            yy3Var.s = true;
            yy3Var.e.setText("");
            yy3Var.s = false;
            xy3 xy3Var = yy3Var.h;
            if (xy3Var != null) {
                xy3Var.Q1(fz3Var.l1);
                yy3Var.h.O1();
                if (yy3Var.h.getSelectedCategory() != null) {
                    ty3Var.L = yy3Var.h.getSelectedCategory().a;
                    xx3 xx3Var = ty3Var.Q;
                    pm.r(xx3Var);
                    pm.h3(xx3Var);
                }
            }
        } else if (TextUtils.isEmpty(fz3Var.k1)) {
            yy3Var.b();
        } else {
            yy3Var.e.setText(fz3Var.k1);
            xy3 xy3Var2 = yy3Var.h;
            if (xy3Var2 != null) {
                xy3Var2.R1(null);
                yy3Var.h.P1();
            }
            pm.r(ty3Var.Q);
            pm.h3(ty3Var.Q);
        }
        yy3Var.a(i, fz3Var.s1);
        cw6.e0(fz3Var.a).E(i == 0 ? 5 : 0);
    }

    @Override // py3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            ky3 ky3Var = this.b;
            if (i >= ky3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = ky3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return c50.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // py3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(pm.M(16.0f) + max);
        this.f.setTranslationY(pm.M(52.0f) + max);
        ky3 ky3Var = this.b;
        float height = ky3Var.getHeight() - ky3Var.getPaddingBottom();
        ky3Var.k3 = max + ky3Var.getPaddingTop();
        ky3Var.l3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = fz3.B1;
        fz3 fz3Var = this.s;
        int i4 = fz3Var.v0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(pm.M(16.0f));
        this.f.setTranslationY(pm.M(52.0f));
        this.b.setPadding(pm.M(5.0f), pm.M(102.0f), pm.M(5.0f), pm.M(fz3Var.r1 ? 0.0f : 40.0f) + pm.n);
        super.onMeasure(i, i2);
    }
}
