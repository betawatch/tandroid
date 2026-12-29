// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class az8 {
    public byte a;
    public final m61 b;
    public final sn e;
    public Drawable i;
    public Drawable j;
    public ic9 k;
    public mie l;
    public uh6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final /* synthetic */ dz8 y;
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

    public az8(dz8 dz8Var, bz8 bz8Var) {
        this.y = dz8Var;
        this.b = new m61(dz8Var);
        this.e = new sn(dz8Var, 0L, 250L, i63.f);
        d(0, bz8Var.b, bz8Var.c);
        c(fj6.M0(bz8Var.a, null));
    }

    public final void a() {
        float f = this.e.f(false, 1.0f);
        if (f == 1.0f) {
            this.n = false;
            if (this.o) {
                this.p = true;
                return;
            }
            return;
        }
        RectF rectF = this.g;
        float f2 = rectF.left;
        RectF rectF2 = this.f;
        float V1 = nm.V1(f2, rectF2.left, f);
        RectF rectF3 = this.d;
        rectF3.left = V1;
        rectF3.right = nm.V1(rectF.right, rectF2.right, f);
    }

    public final float b() {
        boolean z = this.o;
        sn snVar = this.e;
        if (z) {
            return 1.0f - snVar.f(false, 1.0f);
        }
        if (this.n) {
            return snVar.f(false, 1.0f);
        }
        return 1.0f;
    }

    public final void c(String str) {
        mie mieVar = new mie(str, 11.0f, nm.o());
        mieVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mieVar.a();
        this.l = mieVar;
    }

    public final void d(int i, int i2, int i3) {
        dz8 dz8Var = this.y;
        if (i != 0) {
            ic9 ic9Var = new ic9(i, nm.M(56.0f), nm.M(56.0f), false, null);
            ic9Var.N(dz8Var);
            ic9Var.start();
            this.k = ic9Var;
        } else {
            this.k = null;
        }
        this.i = i2 != 0 ? dz8Var.getResources().getDrawable(i2).mutate() : null;
        this.j = i3 != 0 ? dz8Var.getResources().getDrawable(i3).mutate() : null;
        ic9 ic9Var2 = this.k;
        Rect rect = this.h;
        if (ic9Var2 != null) {
            ic9Var2.setBounds(rect);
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

    public az8(dz8 dz8Var) {
        this.y = dz8Var;
        this.b = new m61(dz8Var);
        this.e = new sn(dz8Var, 0L, 250L, i63.f);
    }
}
