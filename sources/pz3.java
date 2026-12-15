// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pz3 extends kz3 {
    public final fz3 b;
    public final oz3 c;
    public final ac5 d;
    public final mz3 e;
    public final tz3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ a04 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz3(a04 a04Var, Context context) {
        super(context);
        this.s = a04Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        fz3 fz3Var = new fz3(context);
        this.b = fz3Var;
        oz3 oz3Var = new oz3(this);
        this.c = oz3Var;
        fz3Var.setAdapter(oz3Var);
        ac5 ac5Var = new ac5(this.h);
        this.d = ac5Var;
        fz3Var.setLayoutManager(ac5Var);
        fz3Var.setClipToPadding(true);
        fz3Var.setVerticalScrollBarEnabled(false);
        ac5Var.O = new is1(this, (byte) 4);
        byte b = 23;
        fz3Var.setOnItemClickListener(new u(this, b));
        fz3Var.setOnScrollListener(new br2(this, (byte) 8));
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 220;
        ve3Var.e = (short) 220;
        ve3Var.f = (short) 160;
        ve3Var.g = (short) 160;
        ve3Var.i = f73.g;
        fz3Var.setItemAnimator(ve3Var);
        addView(fz3Var, h3f.c(-1.0f, -1));
        int i = a04.y1;
        tz3 tz3Var = new tz3(context, a04Var.H0);
        this.f = tz3Var;
        tz3Var.x = new la2(this, b);
        addView(tz3Var, h3f.e(-1, -2, 48));
        mz3 mz3Var = new mz3(this, context, a04Var.H0);
        this.e = mz3Var;
        addView(mz3Var, h3f.c(36.0f, -1));
    }

    @Override // kz3
    public final void a(int i) {
        this.a = i;
        this.b.h3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        oz3 oz3Var = this.c;
        if (!z) {
            oz3Var.D(null);
        }
        a04 a04Var = this.s;
        int i2 = a04Var.i1;
        tz3 tz3Var = this.f;
        if (i2 >= 0) {
            tz3Var.s = true;
            tz3Var.e.setText("");
            tz3Var.s = false;
            sz3 sz3Var = tz3Var.h;
            if (sz3Var != null) {
                sz3Var.O1(a04Var.i1);
                tz3Var.h.M1();
                if (tz3Var.h.getSelectedCategory() != null) {
                    oz3Var.I = tz3Var.h.getSelectedCategory().a;
                    vy3 vy3Var = oz3Var.N;
                    bm.r(vy3Var);
                    bm.f3(vy3Var);
                }
            }
        } else if (TextUtils.isEmpty(a04Var.h1)) {
            tz3Var.b();
        } else {
            tz3Var.e.setText(a04Var.h1);
            sz3 sz3Var2 = tz3Var.h;
            if (sz3Var2 != null) {
                sz3Var2.P1(null);
                tz3Var.h.N1();
            }
            bm.r(oz3Var.N);
            bm.f3(oz3Var.N);
        }
        tz3Var.a(i, a04Var.p1);
        py6.d0(a04Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // kz3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            fz3 fz3Var = this.b;
            if (i >= fz3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = fz3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return o40.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // kz3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(bm.M(16.0f) + max);
        this.f.setTranslationY(bm.M(52.0f) + max);
        fz3 fz3Var = this.b;
        float height = fz3Var.getHeight() - fz3Var.getPaddingBottom();
        fz3Var.i3 = max + fz3Var.getPaddingTop();
        fz3Var.j3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = a04.y1;
        a04 a04Var = this.s;
        int i4 = a04Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(bm.M(16.0f));
        this.f.setTranslationY(bm.M(52.0f));
        this.b.setPadding(bm.M(5.0f), bm.M(102.0f), bm.M(5.0f), bm.M(a04Var.o1 ? 0.0f : 40.0f) + bm.n);
        super.onMeasure(i, i2);
    }
}
