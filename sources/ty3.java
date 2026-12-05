// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ty3 extends oy3 {
    public final jy3 b;
    public final sy3 c;
    public final v95 d;
    public final qy3 e;
    public final xy3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ ez3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty3(ez3 ez3Var, Context context) {
        super(context);
        this.s = ez3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        jy3 jy3Var = new jy3(context);
        this.b = jy3Var;
        sy3 sy3Var = new sy3(this);
        this.c = sy3Var;
        jy3Var.setAdapter(sy3Var);
        v95 v95Var = new v95(this.h);
        this.d = v95Var;
        jy3Var.setLayoutManager(v95Var);
        jy3Var.setClipToPadding(true);
        jy3Var.setVerticalScrollBarEnabled(false);
        v95Var.O = new as1(this, (byte) 4);
        byte b = 23;
        jy3Var.setOnItemClickListener(new u(this, b));
        jy3Var.setOnScrollListener(new hq2(this, (byte) 8));
        yd3 yd3Var = new yd3();
        yd3Var.c = (short) 220;
        yd3Var.e = (short) 220;
        yd3Var.f = (short) 160;
        yd3Var.g = (short) 160;
        yd3Var.i = j63.g;
        jy3Var.setItemAnimator(yd3Var);
        addView(jy3Var, j0f.c(-1.0f, -1));
        int i = ez3.y1;
        xy3 xy3Var = new xy3(context, ez3Var.H0);
        this.f = xy3Var;
        xy3Var.x = new ba2(this, b);
        addView(xy3Var, j0f.e(-1, -2, 48));
        qy3 qy3Var = new qy3(this, context, ez3Var.H0);
        this.e = qy3Var;
        addView(qy3Var, j0f.c(36.0f, -1));
    }

    @Override // oy3
    public final void a(int i) {
        this.a = i;
        this.b.g3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        sy3 sy3Var = this.c;
        if (!z) {
            sy3Var.D(null);
        }
        ez3 ez3Var = this.s;
        int i2 = ez3Var.i1;
        xy3 xy3Var = this.f;
        if (i2 >= 0) {
            xy3Var.s = true;
            xy3Var.e.setText("");
            xy3Var.s = false;
            wy3 wy3Var = xy3Var.h;
            if (wy3Var != null) {
                wy3Var.N1(ez3Var.i1);
                xy3Var.h.L1();
                if (xy3Var.h.getSelectedCategory() != null) {
                    sy3Var.I = xy3Var.h.getSelectedCategory().a;
                    zx3 zx3Var = sy3Var.N;
                    pl.r(zx3Var);
                    pl.e3(zx3Var);
                }
            }
        } else if (TextUtils.isEmpty(ez3Var.h1)) {
            xy3Var.b();
        } else {
            xy3Var.e.setText(ez3Var.h1);
            wy3 wy3Var2 = xy3Var.h;
            if (wy3Var2 != null) {
                wy3Var2.O1(null);
                xy3Var.h.M1();
            }
            pl.r(sy3Var.N);
            pl.e3(sy3Var.N);
        }
        xy3Var.a(i, ez3Var.p1);
        sw6.d0(ez3Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // oy3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            jy3 jy3Var = this.b;
            if (i >= jy3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = jy3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return a10.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // oy3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(pl.M(16.0f) + max);
        this.f.setTranslationY(pl.M(52.0f) + max);
        jy3 jy3Var = this.b;
        float height = jy3Var.getHeight() - jy3Var.getPaddingBottom();
        jy3Var.h3 = max + jy3Var.getPaddingTop();
        jy3Var.i3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = ez3.y1;
        ez3 ez3Var = this.s;
        int i4 = ez3Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(pl.M(16.0f));
        this.f.setTranslationY(pl.M(52.0f));
        this.b.setPadding(pl.M(5.0f), pl.M(102.0f), pl.M(5.0f), pl.M(ez3Var.o1 ? 0.0f : 40.0f) + pl.n);
        super.onMeasure(i, i2);
    }
}
