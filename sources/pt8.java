// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pt8 {
    public byte a;
    public final h51 b;
    public final lm e;
    public Drawable i;
    public Drawable j;
    public r69 k;
    public spb l;
    public be6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final /* synthetic */ st8 y;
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

    public pt8(st8 st8Var, qt8 qt8Var) {
        this.y = st8Var;
        this.b = new h51(st8Var);
        this.e = new lm(st8Var, 0L, 250L, q53.f);
        d(0, qt8Var.b, qt8Var.c);
        c(ve6.M0(qt8Var.a, null));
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
        spb spbVar = new spb(str, 11.0f, gl.o());
        spbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        spbVar.a();
        this.l = spbVar;
    }

    public final void d(int i, int i2, int i3) {
        st8 st8Var = this.y;
        if (i != 0) {
            r69 r69Var = new r69(i, gl.M(56.0f), gl.M(56.0f), false, null);
            r69Var.M(st8Var);
            r69Var.start();
            this.k = r69Var;
        } else {
            this.k = null;
        }
        this.i = i2 != 0 ? st8Var.getResources().getDrawable(i2).mutate() : null;
        this.j = i3 != 0 ? st8Var.getResources().getDrawable(i3).mutate() : null;
        r69 r69Var2 = this.k;
        Rect rect = this.h;
        if (r69Var2 != null) {
            r69Var2.setBounds(rect);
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

    public pt8(st8 st8Var) {
        this.y = st8Var;
        this.b = new h51(st8Var);
        this.e = new lm(st8Var, 0L, 250L, q53.f);
    }
}
