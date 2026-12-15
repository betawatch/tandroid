// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sx8 {
    public byte a;
    public final e61 b;
    public final gn e;
    public Drawable i;
    public Drawable j;
    public db9 k;
    public tub l;
    public nh6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final /* synthetic */ vx8 y;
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

    public sx8(vx8 vx8Var, tx8 tx8Var) {
        this.y = vx8Var;
        this.b = new e61(vx8Var);
        this.e = new gn(vx8Var, 0L, 250L, f73.f);
        d(0, tx8Var.b, tx8Var.c);
        c(hi6.M0(tx8Var.a, null));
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
        float U1 = bm.U1(f, rectF2.left, e);
        RectF rectF3 = this.d;
        rectF3.left = U1;
        rectF3.right = bm.U1(rectF.right, rectF2.right, e);
    }

    public final float b() {
        boolean z = this.o;
        gn gnVar = this.e;
        if (z) {
            return 1.0f - gnVar.e(false, 1.0f);
        }
        if (this.n) {
            return gnVar.e(false, 1.0f);
        }
        return 1.0f;
    }

    public final void c(String str) {
        tub tubVar = new tub(str, 11.0f, bm.o());
        tubVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        tubVar.a();
        this.l = tubVar;
    }

    public final void d(int i, int i2, int i3) {
        vx8 vx8Var = this.y;
        if (i != 0) {
            db9 db9Var = new db9(i, bm.M(56.0f), bm.M(56.0f), false, null);
            db9Var.N(vx8Var);
            db9Var.start();
            this.k = db9Var;
        } else {
            this.k = null;
        }
        this.i = i2 != 0 ? vx8Var.getResources().getDrawable(i2).mutate() : null;
        this.j = i3 != 0 ? vx8Var.getResources().getDrawable(i3).mutate() : null;
        db9 db9Var2 = this.k;
        Rect rect = this.h;
        if (db9Var2 != null) {
            db9Var2.setBounds(rect);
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

    public sx8(vx8 vx8Var) {
        this.y = vx8Var;
        this.b = new e61(vx8Var);
        this.e = new gn(vx8Var, 0L, 250L, f73.f);
    }
}
