// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o49 {
    public byte a;
    public final v61 b;
    public final hn e;
    public Drawable i;
    public Drawable j;
    public bi9 k;
    public y2c l;
    public um6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final /* synthetic */ r49 y;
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

    public o49(r49 r49Var, p49 p49Var) {
        this.y = r49Var;
        this.b = new v61(r49Var);
        this.e = new hn(r49Var, 0L, 250L, i83.f);
        d(0, p49Var.b, p49Var.c);
        c(on6.M0(p49Var.a, null));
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
        float U1 = cm.U1(f, rectF2.left, e);
        RectF rectF3 = this.d;
        rectF3.left = U1;
        rectF3.right = cm.U1(rectF.right, rectF2.right, e);
    }

    public final float b() {
        boolean z = this.o;
        hn hnVar = this.e;
        if (z) {
            return 1.0f - hnVar.e(false, 1.0f);
        }
        if (this.n) {
            return hnVar.e(false, 1.0f);
        }
        return 1.0f;
    }

    public final void c(String str) {
        y2c y2cVar = new y2c(str, 11.0f, cm.o());
        y2cVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        y2cVar.a();
        this.l = y2cVar;
    }

    public final void d(int i, int i2, int i3) {
        r49 r49Var = this.y;
        if (i != 0) {
            bi9 bi9Var = new bi9(i, cm.M(56.0f), cm.M(56.0f), false, null);
            bi9Var.N(r49Var);
            bi9Var.start();
            this.k = bi9Var;
        } else {
            this.k = null;
        }
        this.i = i2 != 0 ? r49Var.getResources().getDrawable(i2).mutate() : null;
        this.j = i3 != 0 ? r49Var.getResources().getDrawable(i3).mutate() : null;
        bi9 bi9Var2 = this.k;
        Rect rect = this.h;
        if (bi9Var2 != null) {
            bi9Var2.setBounds(rect);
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

    public o49(r49 r49Var) {
        this.y = r49Var;
        this.b = new v61(r49Var);
        this.e = new hn(r49Var, 0L, 250L, i83.f);
    }
}
