// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qt8 {
    public byte a;
    public final h51 b;
    public final lm e;
    public Drawable i;
    public Drawable j;
    public t69 k;
    public upb l;
    public ae6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final /* synthetic */ tt8 y;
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

    public qt8(tt8 tt8Var, rt8 rt8Var) {
        this.y = tt8Var;
        this.b = new h51(tt8Var);
        this.e = new lm(tt8Var, 0L, 250L, q53.f);
        d(0, rt8Var.b, rt8Var.c);
        c(ue6.M0(rt8Var.a, null));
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
        float S1 = gl.S1(f, rectF2.left, e);
        RectF rectF3 = this.d;
        rectF3.left = S1;
        rectF3.right = gl.S1(rectF.right, rectF2.right, e);
    }

    public final float b() {
        boolean z = this.o;
        lm lmVar = this.e;
        if (z) {
            return 1.0f - lmVar.e(false, 1.0f);
        }
        if (this.n) {
            return lmVar.e(false, 1.0f);
        }
        return 1.0f;
    }

    public final void c(String str) {
        upb upbVar = new upb(str, 11.0f, gl.o());
        upbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        upbVar.a();
        this.l = upbVar;
    }

    public final void d(int i, int i2, int i3) {
        tt8 tt8Var = this.y;
        if (i != 0) {
            t69 t69Var = new t69(i, gl.M(56.0f), gl.M(56.0f), false, null);
            t69Var.M(tt8Var);
            t69Var.start();
            this.k = t69Var;
        } else {
            this.k = null;
        }
        this.i = i2 != 0 ? tt8Var.getResources().getDrawable(i2).mutate() : null;
        this.j = i3 != 0 ? tt8Var.getResources().getDrawable(i3).mutate() : null;
        t69 t69Var2 = this.k;
        Rect rect = this.h;
        if (t69Var2 != null) {
            t69Var2.setBounds(rect);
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

    public qt8(tt8 tt8Var) {
        this.y = tt8Var;
        this.b = new h51(tt8Var);
        this.e = new lm(tt8Var, 0L, 250L, q53.f);
    }
}
