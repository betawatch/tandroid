// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class m34 extends h34 {
    public final b34 b;
    public final l34 c;
    public final ph5 d;
    public final j34 e;
    public final q34 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ x34 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m34(x34 x34Var, Context context) {
        super(context);
        this.s = x34Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        b34 b34Var = new b34(context);
        this.b = b34Var;
        l34 l34Var = new l34(this);
        this.c = l34Var;
        b34Var.setAdapter(l34Var);
        ph5 ph5Var = new ph5(this.h);
        this.d = ph5Var;
        b34Var.setLayoutManager(ph5Var);
        b34Var.setClipToPadding(true);
        b34Var.setVerticalScrollBarEnabled(false);
        ph5Var.O = new rt0(this, (byte) 5);
        b34Var.setOnItemClickListener(new t(this, (byte) 24));
        b34Var.setOnScrollListener(new ss2(this, (byte) 9));
        kh3 kh3Var = new kh3();
        kh3Var.c = (short) 220;
        kh3Var.e = (short) 220;
        kh3Var.f = (short) 160;
        kh3Var.g = (short) 160;
        kh3Var.i = c93.g;
        b34Var.setItemAnimator(kh3Var);
        addView(b34Var, hyg.c(-1.0f, -1));
        int i = x34.B1;
        q34 q34Var = new q34(context, x34Var.K0);
        this.f = q34Var;
        q34Var.x = new gc2(this, (byte) 23);
        addView(q34Var, hyg.e(-1, -2, 48));
        j34 j34Var = new j34(this, context, x34Var.K0);
        this.e = j34Var;
        addView(j34Var, hyg.c(36.0f, -1));
    }

    @Override // h34
    public final void a(int i) {
        this.a = i;
        this.b.j3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        l34 l34Var = this.c;
        if (!z) {
            l34Var.D(null);
        }
        x34 x34Var = this.s;
        int i2 = x34Var.l1;
        q34 q34Var = this.f;
        if (i2 >= 0) {
            q34Var.s = true;
            q34Var.e.setText("");
            q34Var.s = false;
            p34 p34Var = q34Var.h;
            if (p34Var != null) {
                p34Var.Q1(x34Var.l1);
                q34Var.h.O1();
                if (q34Var.h.getSelectedCategory() != null) {
                    l34Var.L = q34Var.h.getSelectedCategory().a;
                    f24 f24Var = l34Var.Q;
                    an.r(f24Var);
                    an.h3(f24Var);
                }
            }
        } else if (TextUtils.isEmpty(x34Var.k1)) {
            q34Var.b();
        } else {
            q34Var.e.setText(x34Var.k1);
            p34 p34Var2 = q34Var.h;
            if (p34Var2 != null) {
                p34Var2.R1(null);
                q34Var.h.P1();
            }
            an.r(l34Var.Q);
            an.h3(l34Var.Q);
        }
        q34Var.a(i, x34Var.s1);
        c57.e0(x34Var.a).E(i == 0 ? 5 : 0);
    }

    @Override // h34
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            b34 b34Var = this.b;
            if (i >= b34Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = b34Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return w50.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // h34
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(an.M(16.0f) + max);
        this.f.setTranslationY(an.M(52.0f) + max);
        b34 b34Var = this.b;
        float height = b34Var.getHeight() - b34Var.getPaddingBottom();
        b34Var.k3 = max + b34Var.getPaddingTop();
        b34Var.l3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = x34.B1;
        x34 x34Var = this.s;
        int i4 = x34Var.v0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(an.M(16.0f));
        this.f.setTranslationY(an.M(52.0f));
        this.b.setPadding(an.M(5.0f), an.M(102.0f), an.M(5.0f), an.M(x34Var.r1 ? 0.0f : 40.0f) + an.n);
        super.onMeasure(i, i2);
    }
}
