// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ry3 extends my3 {
    public final hy3 b;
    public final qy3 c;
    public final m95 d;
    public final oy3 e;
    public final vy3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ cz3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry3(cz3 cz3Var, Context context) {
        super(context);
        this.s = cz3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        hy3 hy3Var = new hy3(context);
        this.b = hy3Var;
        qy3 qy3Var = new qy3(this);
        this.c = qy3Var;
        hy3Var.setAdapter(qy3Var);
        m95 m95Var = new m95(this.h);
        this.d = m95Var;
        hy3Var.setLayoutManager(m95Var);
        hy3Var.setClipToPadding(true);
        hy3Var.setVerticalScrollBarEnabled(false);
        m95Var.O = new as1(this, (byte) 4);
        byte b = 23;
        hy3Var.setOnItemClickListener(new u(this, b));
        hy3Var.setOnScrollListener(new gq2(this, (byte) 8));
        yd3 yd3Var = new yd3();
        yd3Var.c = (short) 220;
        yd3Var.e = (short) 220;
        yd3Var.f = (short) 160;
        yd3Var.g = (short) 160;
        yd3Var.i = j63.g;
        hy3Var.setItemAnimator(yd3Var);
        addView(hy3Var, tye.c(-1.0f, -1));
        int i = cz3.y1;
        vy3 vy3Var = new vy3(context, cz3Var.H0);
        this.f = vy3Var;
        vy3Var.x = new ba2(this, b);
        addView(vy3Var, tye.e(-1, -2, 48));
        oy3 oy3Var = new oy3(this, context, cz3Var.H0);
        this.e = oy3Var;
        addView(oy3Var, tye.c(36.0f, -1));
    }

    @Override // my3
    public final void a(int i) {
        this.a = i;
        this.b.g3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        qy3 qy3Var = this.c;
        if (!z) {
            qy3Var.D(null);
        }
        cz3 cz3Var = this.s;
        int i2 = cz3Var.i1;
        vy3 vy3Var = this.f;
        if (i2 >= 0) {
            vy3Var.s = true;
            vy3Var.e.setText("");
            vy3Var.s = false;
            uy3 uy3Var = vy3Var.h;
            if (uy3Var != null) {
                uy3Var.O1(cz3Var.i1);
                vy3Var.h.M1();
                if (vy3Var.h.getSelectedCategory() != null) {
                    qy3Var.I = vy3Var.h.getSelectedCategory().a;
                    xx3 xx3Var = qy3Var.N;
                    ol.r(xx3Var);
                    ol.d3(xx3Var);
                }
            }
        } else if (TextUtils.isEmpty(cz3Var.h1)) {
            vy3Var.b();
        } else {
            vy3Var.e.setText(cz3Var.h1);
            uy3 uy3Var2 = vy3Var.h;
            if (uy3Var2 != null) {
                uy3Var2.P1(null);
                vy3Var.h.N1();
            }
            ol.r(qy3Var.N);
            ol.d3(qy3Var.N);
        }
        vy3Var.a(i, cz3Var.p1);
        hw6.d0(cz3Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // my3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            hy3 hy3Var = this.b;
            if (i >= hy3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = hy3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return z00.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // my3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(ol.M(16.0f) + max);
        this.f.setTranslationY(ol.M(52.0f) + max);
        hy3 hy3Var = this.b;
        float height = hy3Var.getHeight() - hy3Var.getPaddingBottom();
        hy3Var.h3 = max + hy3Var.getPaddingTop();
        hy3Var.i3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = cz3.y1;
        cz3 cz3Var = this.s;
        int i4 = cz3Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(ol.M(16.0f));
        this.f.setTranslationY(ol.M(52.0f));
        this.b.setPadding(ol.M(5.0f), ol.M(102.0f), ol.M(5.0f), ol.M(cz3Var.o1 ? 0.0f : 40.0f) + ol.n);
        super.onMeasure(i, i2);
    }
}
