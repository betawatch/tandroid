// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bz3 extends wy3 {
    public final ry3 b;
    public final az3 c;
    public final gb5 d;
    public final yy3 e;
    public final fz3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ mz3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz3(mz3 mz3Var, Context context) {
        super(context);
        this.s = mz3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        ry3 ry3Var = new ry3(context);
        this.b = ry3Var;
        az3 az3Var = new az3(this);
        this.c = az3Var;
        ry3Var.setAdapter(az3Var);
        gb5 gb5Var = new gb5(this.h);
        this.d = gb5Var;
        ry3Var.setLayoutManager(gb5Var);
        ry3Var.setClipToPadding(true);
        ry3Var.setVerticalScrollBarEnabled(false);
        gb5Var.O = new ls1(this, (byte) 4);
        byte b = 23;
        ry3Var.setOnItemClickListener(new u(this, b));
        ry3Var.setOnScrollListener(new qq2(this, (byte) 8));
        je3 je3Var = new je3();
        je3Var.c = (short) 220;
        je3Var.e = (short) 220;
        je3Var.f = (short) 160;
        je3Var.g = (short) 160;
        je3Var.i = t63.g;
        ry3Var.setItemAnimator(je3Var);
        addView(ry3Var, k1f.c(-1.0f, -1));
        int i = mz3.y1;
        fz3 fz3Var = new fz3(context, mz3Var.H0);
        this.f = fz3Var;
        fz3Var.x = new ka2(this, b);
        addView(fz3Var, k1f.e(-1, -2, 48));
        yy3 yy3Var = new yy3(this, context, mz3Var.H0);
        this.e = yy3Var;
        addView(yy3Var, k1f.c(36.0f, -1));
    }

    @Override // wy3
    public final void a(int i) {
        this.a = i;
        this.b.h3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        az3 az3Var = this.c;
        if (!z) {
            az3Var.D(null);
        }
        mz3 mz3Var = this.s;
        int i2 = mz3Var.i1;
        fz3 fz3Var = this.f;
        if (i2 >= 0) {
            fz3Var.s = true;
            fz3Var.e.setText("");
            fz3Var.s = false;
            ez3 ez3Var = fz3Var.h;
            if (ez3Var != null) {
                ez3Var.O1(mz3Var.i1);
                fz3Var.h.M1();
                if (fz3Var.h.getSelectedCategory() != null) {
                    az3Var.I = fz3Var.h.getSelectedCategory().a;
                    ux3 ux3Var = az3Var.N;
                    bm.r(ux3Var);
                    bm.f3(ux3Var);
                }
            }
        } else if (TextUtils.isEmpty(mz3Var.h1)) {
            fz3Var.b();
        } else {
            fz3Var.e.setText(mz3Var.h1);
            ez3 ez3Var2 = fz3Var.h;
            if (ez3Var2 != null) {
                ez3Var2.P1(null);
                fz3Var.h.N1();
            }
            bm.r(az3Var.N);
            bm.f3(az3Var.N);
        }
        fz3Var.a(i, mz3Var.p1);
        dy6.d0(mz3Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // wy3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            ry3 ry3Var = this.b;
            if (i >= ry3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = ry3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return k10.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // wy3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(bm.M(16.0f) + max);
        this.f.setTranslationY(bm.M(52.0f) + max);
        ry3 ry3Var = this.b;
        float height = ry3Var.getHeight() - ry3Var.getPaddingBottom();
        ry3Var.i3 = max + ry3Var.getPaddingTop();
        ry3Var.j3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = mz3.y1;
        mz3 mz3Var = this.s;
        int i4 = mz3Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(bm.M(16.0f));
        this.f.setTranslationY(bm.M(52.0f));
        this.b.setPadding(bm.M(5.0f), bm.M(102.0f), bm.M(5.0f), bm.M(mz3Var.o1 ? 0.0f : 40.0f) + bm.n);
        super.onMeasure(i, i2);
    }
}
