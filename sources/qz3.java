// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qz3 extends lz3 {
    public final gz3 b;
    public final pz3 c;
    public final bc5 d;
    public final nz3 e;
    public final uz3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ b04 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz3(b04 b04Var, Context context) {
        super(context);
        this.s = b04Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        gz3 gz3Var = new gz3(context);
        this.b = gz3Var;
        pz3 pz3Var = new pz3(this);
        this.c = pz3Var;
        gz3Var.setAdapter(pz3Var);
        bc5 bc5Var = new bc5(this.h);
        this.d = bc5Var;
        gz3Var.setLayoutManager(bc5Var);
        gz3Var.setClipToPadding(true);
        gz3Var.setVerticalScrollBarEnabled(false);
        bc5Var.O = new is1(this, (byte) 4);
        byte b = 23;
        gz3Var.setOnItemClickListener(new u(this, b));
        gz3Var.setOnScrollListener(new br2(this, (byte) 8));
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 220;
        ve3Var.e = (short) 220;
        ve3Var.f = (short) 160;
        ve3Var.g = (short) 160;
        ve3Var.i = f73.g;
        gz3Var.setItemAnimator(ve3Var);
        addView(gz3Var, j3f.c(-1.0f, -1));
        int i = b04.y1;
        uz3 uz3Var = new uz3(context, b04Var.H0);
        this.f = uz3Var;
        uz3Var.x = new la2(this, b);
        addView(uz3Var, j3f.e(-1, -2, 48));
        nz3 nz3Var = new nz3(this, context, b04Var.H0);
        this.e = nz3Var;
        addView(nz3Var, j3f.c(36.0f, -1));
    }

    @Override // lz3
    public final void a(int i) {
        this.a = i;
        this.b.h3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        pz3 pz3Var = this.c;
        if (!z) {
            pz3Var.D(null);
        }
        b04 b04Var = this.s;
        int i2 = b04Var.i1;
        uz3 uz3Var = this.f;
        if (i2 >= 0) {
            uz3Var.s = true;
            uz3Var.e.setText("");
            uz3Var.s = false;
            tz3 tz3Var = uz3Var.h;
            if (tz3Var != null) {
                tz3Var.O1(b04Var.i1);
                uz3Var.h.M1();
                if (uz3Var.h.getSelectedCategory() != null) {
                    pz3Var.I = uz3Var.h.getSelectedCategory().a;
                    wy3 wy3Var = pz3Var.N;
                    bm.r(wy3Var);
                    bm.f3(wy3Var);
                }
            }
        } else if (TextUtils.isEmpty(b04Var.h1)) {
            uz3Var.b();
        } else {
            uz3Var.e.setText(b04Var.h1);
            tz3 tz3Var2 = uz3Var.h;
            if (tz3Var2 != null) {
                tz3Var2.P1(null);
                uz3Var.h.N1();
            }
            bm.r(pz3Var.N);
            bm.f3(pz3Var.N);
        }
        uz3Var.a(i, b04Var.p1);
        qy6.d0(b04Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // lz3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            gz3 gz3Var = this.b;
            if (i >= gz3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = gz3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return o40.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // lz3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(bm.M(16.0f) + max);
        this.f.setTranslationY(bm.M(52.0f) + max);
        gz3 gz3Var = this.b;
        float height = gz3Var.getHeight() - gz3Var.getPaddingBottom();
        gz3Var.i3 = max + gz3Var.getPaddingTop();
        gz3Var.j3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = b04.y1;
        b04 b04Var = this.s;
        int i4 = b04Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(bm.M(16.0f));
        this.f.setTranslationY(bm.M(52.0f));
        this.b.setPadding(bm.M(5.0f), bm.M(102.0f), bm.M(5.0f), bm.M(b04Var.o1 ? 0.0f : 40.0f) + bm.n);
        super.onMeasure(i, i2);
    }
}
