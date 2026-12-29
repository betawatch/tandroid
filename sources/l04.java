// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l04 extends g04 {
    public final b04 b;
    public final k04 c;
    public final pd5 d;
    public final i04 e;
    public final p04 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ w04 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l04(w04 w04Var, Context context) {
        super(context);
        this.s = w04Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        b04 b04Var = new b04(context);
        this.b = b04Var;
        k04 k04Var = new k04(this);
        this.c = k04Var;
        b04Var.setAdapter(k04Var);
        pd5 pd5Var = new pd5(this.h);
        this.d = pd5Var;
        b04Var.setLayoutManager(pd5Var);
        b04Var.setClipToPadding(true);
        b04Var.setVerticalScrollBarEnabled(false);
        pd5Var.O = new ts0(this, (byte) 5);
        b04Var.setOnItemClickListener(new t(this, (byte) 24));
        b04Var.setOnScrollListener(new fq2(this, (byte) 9));
        re3 re3Var = new re3();
        re3Var.c = (short) 220;
        re3Var.e = (short) 220;
        re3Var.f = (short) 160;
        re3Var.g = (short) 160;
        re3Var.i = i63.g;
        b04Var.setItemAnimator(re3Var);
        addView(b04Var, euh.c(-1.0f, -1));
        int i = w04.B1;
        p04 p04Var = new p04(context, w04Var.K0);
        this.f = p04Var;
        p04Var.x = new ga2(this, (byte) 23);
        addView(p04Var, euh.e(-1, -2, 48));
        i04 i04Var = new i04(this, context, w04Var.K0);
        this.e = i04Var;
        addView(i04Var, euh.c(36.0f, -1));
    }

    @Override // g04
    public final void a(int i) {
        this.a = i;
        this.b.j3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        k04 k04Var = this.c;
        if (!z) {
            k04Var.D(null);
        }
        w04 w04Var = this.s;
        int i2 = w04Var.l1;
        p04 p04Var = this.f;
        if (i2 >= 0) {
            p04Var.s = true;
            p04Var.e.setText("");
            p04Var.s = false;
            o04 o04Var = p04Var.h;
            if (o04Var != null) {
                o04Var.Q1(w04Var.l1);
                p04Var.h.O1();
                if (p04Var.h.getSelectedCategory() != null) {
                    k04Var.L = p04Var.h.getSelectedCategory().a;
                    xy3 xy3Var = k04Var.Q;
                    nm.r(xy3Var);
                    nm.h3(xy3Var);
                }
            }
        } else if (TextUtils.isEmpty(w04Var.k1)) {
            p04Var.b();
        } else {
            p04Var.e.setText(w04Var.k1);
            o04 o04Var2 = p04Var.h;
            if (o04Var2 != null) {
                o04Var2.R1(null);
                p04Var.h.P1();
            }
            nm.r(k04Var.Q);
            nm.h3(k04Var.Q);
        }
        p04Var.a(i, w04Var.s1);
        zz6.e0(w04Var.a).E(i == 0 ? 5 : 0);
    }

    @Override // g04
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            b04 b04Var = this.b;
            if (i >= b04Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = b04Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return h50.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // g04
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(nm.M(16.0f) + max);
        this.f.setTranslationY(nm.M(52.0f) + max);
        b04 b04Var = this.b;
        float height = b04Var.getHeight() - b04Var.getPaddingBottom();
        b04Var.k3 = max + b04Var.getPaddingTop();
        b04Var.l3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = w04.B1;
        w04 w04Var = this.s;
        int i4 = w04Var.v0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(nm.M(16.0f));
        this.f.setTranslationY(nm.M(52.0f));
        this.b.setPadding(nm.M(5.0f), nm.M(102.0f), nm.M(5.0f), nm.M(w04Var.r1 ? 0.0f : 40.0f) + nm.n);
        super.onMeasure(i, i2);
    }
}
