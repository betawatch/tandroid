// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class n34 extends i34 {
    public final c34 b;
    public final m34 c;
    public final rh5 d;
    public final k34 e;
    public final r34 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ y34 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n34(y34 y34Var, Context context) {
        super(context);
        this.s = y34Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        c34 c34Var = new c34(context);
        this.b = c34Var;
        m34 m34Var = new m34(this);
        this.c = m34Var;
        c34Var.setAdapter(m34Var);
        rh5 rh5Var = new rh5(this.h);
        this.d = rh5Var;
        c34Var.setLayoutManager(rh5Var);
        c34Var.setClipToPadding(true);
        c34Var.setVerticalScrollBarEnabled(false);
        rh5Var.O = new rt0(this, (byte) 5);
        c34Var.setOnItemClickListener(new t(this, (byte) 24));
        c34Var.setOnScrollListener(new ts2(this, (byte) 9));
        lh3 lh3Var = new lh3();
        lh3Var.c = (short) 220;
        lh3Var.e = (short) 220;
        lh3Var.f = (short) 160;
        lh3Var.g = (short) 160;
        lh3Var.i = d93.g;
        c34Var.setItemAnimator(lh3Var);
        addView(c34Var, tzg.c(-1.0f, -1));
        int i = y34.B1;
        r34 r34Var = new r34(context, y34Var.K0);
        this.f = r34Var;
        r34Var.x = new hc2(this, (byte) 23);
        addView(r34Var, tzg.e(-1, -2, 48));
        k34 k34Var = new k34(this, context, y34Var.K0);
        this.e = k34Var;
        addView(k34Var, tzg.c(36.0f, -1));
    }

    @Override // i34
    public final void a(int i) {
        this.a = i;
        this.b.j3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        m34 m34Var = this.c;
        if (!z) {
            m34Var.D(null);
        }
        y34 y34Var = this.s;
        int i2 = y34Var.l1;
        r34 r34Var = this.f;
        if (i2 >= 0) {
            r34Var.s = true;
            r34Var.e.setText("");
            r34Var.s = false;
            q34 q34Var = r34Var.h;
            if (q34Var != null) {
                q34Var.Q1(y34Var.l1);
                r34Var.h.O1();
                if (r34Var.h.getSelectedCategory() != null) {
                    m34Var.L = r34Var.h.getSelectedCategory().a;
                    g24 g24Var = m34Var.Q;
                    an.r(g24Var);
                    an.h3(g24Var);
                }
            }
        } else if (TextUtils.isEmpty(y34Var.k1)) {
            r34Var.b();
        } else {
            r34Var.e.setText(y34Var.k1);
            q34 q34Var2 = r34Var.h;
            if (q34Var2 != null) {
                q34Var2.R1(null);
                r34Var.h.P1();
            }
            an.r(m34Var.Q);
            an.h3(m34Var.Q);
        }
        r34Var.a(i, y34Var.s1);
        q57.e0(y34Var.a).E(i == 0 ? 5 : 0);
    }

    @Override // i34
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            c34 c34Var = this.b;
            if (i >= c34Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = c34Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return w50.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // i34
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(an.M(16.0f) + max);
        this.f.setTranslationY(an.M(52.0f) + max);
        c34 c34Var = this.b;
        float height = c34Var.getHeight() - c34Var.getPaddingBottom();
        c34Var.k3 = max + c34Var.getPaddingTop();
        c34Var.l3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = y34.B1;
        y34 y34Var = this.s;
        int i4 = y34Var.v0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(an.M(16.0f));
        this.f.setTranslationY(an.M(52.0f));
        this.b.setPadding(an.M(5.0f), an.M(102.0f), an.M(5.0f), an.M(y34Var.r1 ? 0.0f : 40.0f) + an.n);
        super.onMeasure(i, i2);
    }
}
