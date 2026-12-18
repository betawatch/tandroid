// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k24 extends f24 {
    public final z14 b;
    public final j24 c;
    public final tg5 d;
    public final h24 e;
    public final o24 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ v24 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k24(v24 v24Var, Context context) {
        super(context);
        this.s = v24Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        z14 z14Var = new z14(context);
        this.b = z14Var;
        j24 j24Var = new j24(this);
        this.c = j24Var;
        z14Var.setAdapter(j24Var);
        tg5 tg5Var = new tg5(this.h);
        this.d = tg5Var;
        z14Var.setLayoutManager(tg5Var);
        z14Var.setClipToPadding(true);
        z14Var.setVerticalScrollBarEnabled(false);
        tg5Var.O = new ws0(this, (byte) 5);
        byte b = 23;
        z14Var.setOnItemClickListener(new t(this, b));
        z14Var.setOnScrollListener(new gs2(this, (byte) 8));
        pg3 pg3Var = new pg3();
        pg3Var.c = (short) 220;
        pg3Var.e = (short) 220;
        pg3Var.f = (short) 160;
        pg3Var.g = (short) 160;
        pg3Var.i = i83.g;
        z14Var.setItemAnimator(pg3Var);
        addView(z14Var, zdf.c(-1.0f, -1));
        int i = v24.B1;
        o24 o24Var = new o24(context, v24Var.K0);
        this.f = o24Var;
        o24Var.x = new ob2(this, b);
        addView(o24Var, zdf.e(-1, -2, 48));
        h24 h24Var = new h24(this, context, v24Var.K0);
        this.e = h24Var;
        addView(h24Var, zdf.c(36.0f, -1));
    }

    @Override // f24
    public final void a(int i) {
        this.a = i;
        this.b.k3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        j24 j24Var = this.c;
        if (!z) {
            j24Var.D(null);
        }
        v24 v24Var = this.s;
        int i2 = v24Var.l1;
        o24 o24Var = this.f;
        if (i2 >= 0) {
            o24Var.s = true;
            o24Var.e.setText("");
            o24Var.s = false;
            n24 n24Var = o24Var.h;
            if (n24Var != null) {
                n24Var.O1(v24Var.l1);
                o24Var.h.M1();
                if (o24Var.h.getSelectedCategory() != null) {
                    j24Var.L = o24Var.h.getSelectedCategory().a;
                    b24 b24Var = j24Var.Q;
                    cm.r(b24Var);
                    cm.f3(b24Var);
                }
            }
        } else if (TextUtils.isEmpty(v24Var.k1)) {
            o24Var.b();
        } else {
            o24Var.e.setText(v24Var.k1);
            n24 n24Var2 = o24Var.h;
            if (n24Var2 != null) {
                n24Var2.P1(null);
                o24Var.h.N1();
            }
            cm.r(j24Var.Q);
            cm.f3(j24Var.Q);
        }
        o24Var.a(i, v24Var.s1);
        l47.d0(v24Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // f24
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            z14 z14Var = this.b;
            if (i >= z14Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = z14Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return y40.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // f24
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(cm.M(16.0f) + max);
        this.f.setTranslationY(cm.M(52.0f) + max);
        z14 z14Var = this.b;
        float height = z14Var.getHeight() - z14Var.getPaddingBottom();
        z14Var.l3 = max + z14Var.getPaddingTop();
        z14Var.m3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = v24.B1;
        v24 v24Var = this.s;
        int i4 = v24Var.v0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(cm.M(16.0f));
        this.f.setTranslationY(cm.M(52.0f));
        this.b.setPadding(cm.M(5.0f), cm.M(102.0f), cm.M(5.0f), cm.M(v24Var.r1 ? 0.0f : 40.0f) + cm.n);
        super.onMeasure(i, i2);
    }
}
