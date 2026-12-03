// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sy3 extends ny3 {
    public final iy3 b;
    public final ry3 c;
    public final n95 d;
    public final py3 e;
    public final wy3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ dz3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy3(dz3 dz3Var, Context context) {
        super(context);
        this.s = dz3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        iy3 iy3Var = new iy3(context);
        this.b = iy3Var;
        ry3 ry3Var = new ry3(this);
        this.c = ry3Var;
        iy3Var.setAdapter(ry3Var);
        n95 n95Var = new n95(this.h);
        this.d = n95Var;
        iy3Var.setLayoutManager(n95Var);
        iy3Var.setClipToPadding(true);
        iy3Var.setVerticalScrollBarEnabled(false);
        n95Var.O = new bs1(this, (byte) 4);
        byte b = 23;
        iy3Var.setOnItemClickListener(new u(this, b));
        iy3Var.setOnScrollListener(new hq2(this, (byte) 8));
        zd3 zd3Var = new zd3();
        zd3Var.c = (short) 220;
        zd3Var.e = (short) 220;
        zd3Var.f = (short) 160;
        zd3Var.g = (short) 160;
        zd3Var.i = k63.g;
        iy3Var.setItemAnimator(zd3Var);
        addView(iy3Var, sye.c(-1.0f, -1));
        int i = dz3.y1;
        wy3 wy3Var = new wy3(context, dz3Var.H0);
        this.f = wy3Var;
        wy3Var.x = new ca2(this, b);
        addView(wy3Var, sye.e(-1, -2, 48));
        py3 py3Var = new py3(this, context, dz3Var.H0);
        this.e = py3Var;
        addView(py3Var, sye.c(36.0f, -1));
    }

    @Override // ny3
    public final void a(int i) {
        this.a = i;
        this.b.g3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        ry3 ry3Var = this.c;
        if (!z) {
            ry3Var.D(null);
        }
        dz3 dz3Var = this.s;
        int i2 = dz3Var.i1;
        wy3 wy3Var = this.f;
        if (i2 >= 0) {
            wy3Var.s = true;
            wy3Var.e.setText("");
            wy3Var.s = false;
            vy3 vy3Var = wy3Var.h;
            if (vy3Var != null) {
                vy3Var.O1(dz3Var.i1);
                wy3Var.h.M1();
                if (wy3Var.h.getSelectedCategory() != null) {
                    ry3Var.I = wy3Var.h.getSelectedCategory().a;
                    yx3 yx3Var = ry3Var.N;
                    pl.r(yx3Var);
                    pl.e3(yx3Var);
                }
            }
        } else if (TextUtils.isEmpty(dz3Var.h1)) {
            wy3Var.b();
        } else {
            wy3Var.e.setText(dz3Var.h1);
            vy3 vy3Var2 = wy3Var.h;
            if (vy3Var2 != null) {
                vy3Var2.P1(null);
                wy3Var.h.N1();
            }
            pl.r(ry3Var.N);
            pl.e3(ry3Var.N);
        }
        wy3Var.a(i, dz3Var.p1);
        iw6.d0(dz3Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // ny3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            iy3 iy3Var = this.b;
            if (i >= iy3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = iy3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return a10.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // ny3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(pl.M(16.0f) + max);
        this.f.setTranslationY(pl.M(52.0f) + max);
        iy3 iy3Var = this.b;
        float height = iy3Var.getHeight() - iy3Var.getPaddingBottom();
        iy3Var.h3 = max + iy3Var.getPaddingTop();
        iy3Var.i3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = dz3.y1;
        dz3 dz3Var = this.s;
        int i4 = dz3Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(pl.M(16.0f));
        this.f.setTranslationY(pl.M(52.0f));
        this.b.setPadding(pl.M(5.0f), pl.M(102.0f), pl.M(5.0f), pl.M(dz3Var.o1 ? 0.0f : 40.0f) + pl.n);
        super.onMeasure(i, i2);
    }
}
