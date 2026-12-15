// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nz3 extends iz3 {
    public final dz3 b;
    public final mz3 c;
    public final yb5 d;
    public final kz3 e;
    public final rz3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ yz3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz3(yz3 yz3Var, Context context) {
        super(context);
        this.s = yz3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        dz3 dz3Var = new dz3(context);
        this.b = dz3Var;
        mz3 mz3Var = new mz3(this);
        this.c = mz3Var;
        dz3Var.setAdapter(mz3Var);
        yb5 yb5Var = new yb5(this.h);
        this.d = yb5Var;
        dz3Var.setLayoutManager(yb5Var);
        dz3Var.setClipToPadding(true);
        dz3Var.setVerticalScrollBarEnabled(false);
        yb5Var.O = new is1(this, (byte) 4);
        byte b = 23;
        dz3Var.setOnItemClickListener(new u(this, b));
        dz3Var.setOnScrollListener(new br2(this, (byte) 8));
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 220;
        ve3Var.e = (short) 220;
        ve3Var.f = (short) 160;
        ve3Var.g = (short) 160;
        ve3Var.i = f73.g;
        dz3Var.setItemAnimator(ve3Var);
        addView(dz3Var, x2f.c(-1.0f, -1));
        int i = yz3.y1;
        rz3 rz3Var = new rz3(context, yz3Var.H0);
        this.f = rz3Var;
        rz3Var.x = new la2(this, b);
        addView(rz3Var, x2f.e(-1, -2, 48));
        kz3 kz3Var = new kz3(this, context, yz3Var.H0);
        this.e = kz3Var;
        addView(kz3Var, x2f.c(36.0f, -1));
    }

    @Override // iz3
    public final void a(int i) {
        this.a = i;
        this.b.h3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        mz3 mz3Var = this.c;
        if (!z) {
            mz3Var.D(null);
        }
        yz3 yz3Var = this.s;
        int i2 = yz3Var.i1;
        rz3 rz3Var = this.f;
        if (i2 >= 0) {
            rz3Var.s = true;
            rz3Var.e.setText("");
            rz3Var.s = false;
            qz3 qz3Var = rz3Var.h;
            if (qz3Var != null) {
                qz3Var.O1(yz3Var.i1);
                rz3Var.h.M1();
                if (rz3Var.h.getSelectedCategory() != null) {
                    mz3Var.I = rz3Var.h.getSelectedCategory().a;
                    ty3 ty3Var = mz3Var.N;
                    bm.r(ty3Var);
                    bm.f3(ty3Var);
                }
            }
        } else if (TextUtils.isEmpty(yz3Var.h1)) {
            rz3Var.b();
        } else {
            rz3Var.e.setText(yz3Var.h1);
            qz3 qz3Var2 = rz3Var.h;
            if (qz3Var2 != null) {
                qz3Var2.P1(null);
                rz3Var.h.N1();
            }
            bm.r(mz3Var.N);
            bm.f3(mz3Var.N);
        }
        rz3Var.a(i, yz3Var.p1);
        my6.d0(yz3Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // iz3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            dz3 dz3Var = this.b;
            if (i >= dz3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = dz3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return o40.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // iz3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(bm.M(16.0f) + max);
        this.f.setTranslationY(bm.M(52.0f) + max);
        dz3 dz3Var = this.b;
        float height = dz3Var.getHeight() - dz3Var.getPaddingBottom();
        dz3Var.i3 = max + dz3Var.getPaddingTop();
        dz3Var.j3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = yz3.y1;
        yz3 yz3Var = this.s;
        int i4 = yz3Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(bm.M(16.0f));
        this.f.setTranslationY(bm.M(52.0f));
        this.b.setPadding(bm.M(5.0f), bm.M(102.0f), bm.M(5.0f), bm.M(yz3Var.o1 ? 0.0f : 40.0f) + bm.n);
        super.onMeasure(i, i2);
    }
}
