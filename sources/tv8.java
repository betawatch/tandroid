// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tv8 {
    public byte a;
    public final z51 b;
    public final zm e;
    public Drawable i;
    public Drawable j;
    public d99 k;
    public hsb l;
    public lf6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final /* synthetic */ wv8 y;
    public final RectF c = new RectF();
    public final RectF d = new RectF();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    public final Rect h = new Rect();
    public float m = 1.0f;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public final float q = 1.0f;
    public short v = 0;

    public tv8(wv8 wv8Var, uv8 uv8Var) {
        this.y = wv8Var;
        this.b = new z51(wv8Var);
        this.e = new zm(wv8Var, 0L, 250L, n63.f);
        d(0, uv8Var.b, uv8Var.c);
        c(fg6.M0(uv8Var.a, null));
    }

    public final void a() {
        float e = this.e.e(false, 1.0f);
        if (e == 1.0f) {
            this.n = false;
            if (this.o) {
                this.p = true;
                return;
            }
            return;
        }
        RectF rectF = this.g;
        float f = rectF.left;
        RectF rectF2 = this.f;
        float T1 = ul.T1(f, rectF2.left, e);
        RectF rectF3 = this.d;
        rectF3.left = T1;
        rectF3.right = ul.T1(rectF.right, rectF2.right, e);
    }

    public final float b() {
        boolean z = this.o;
        zm zmVar = this.e;
        if (z) {
            return 1.0f - zmVar.e(false, 1.0f);
        }
        if (this.n) {
            return zmVar.e(false, 1.0f);
        }
        return 1.0f;
    }

    public final void c(String str) {
        hsb hsbVar = new hsb(str, 11.0f, ul.o());
        hsbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        hsbVar.a();
        this.l = hsbVar;
    }

    public final void d(int i, int i2, int i3) {
        wv8 wv8Var = this.y;
        if (i != 0) {
            d99 d99Var = new d99(i, ul.M(56.0f), ul.M(56.0f), false, null);
            d99Var.N(wv8Var);
            d99Var.start();
            this.k = d99Var;
        } else {
            this.k = null;
        }
        this.i = i2 != 0 ? wv8Var.getResources().getDrawable(i2).mutate() : null;
        this.j = i3 != 0 ? wv8Var.getResources().getDrawable(i3).mutate() : null;
        d99 d99Var2 = this.k;
        Rect rect = this.h;
        if (d99Var2 != null) {
            d99Var2.setBounds(rect);
        }
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.j;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    public tv8(wv8 wv8Var) {
        this.y = wv8Var;
        this.b = new z51(wv8Var);
        this.e = new zm(wv8Var, 0L, 250L, n63.f);
    }
}
