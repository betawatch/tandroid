// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ms8 {
    public byte a;
    public final w41 b;
    public final mm e;
    public Drawable i;
    public Drawable j;
    public p59 k;
    public mob l;
    public dd6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final /* synthetic */ ps8 y;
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

    public ms8(ps8 ps8Var, ns8 ns8Var) {
        this.y = ps8Var;
        this.b = new w41(ps8Var);
        this.e = new mm(ps8Var, 0L, 250L, v43.f);
        d(0, ns8Var.b, ns8Var.c);
        c(xd6.M0(ns8Var.a, null));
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
        float S1 = hl.S1(f, rectF2.left, e);
        RectF rectF3 = this.d;
        rectF3.left = S1;
        rectF3.right = hl.S1(rectF.right, rectF2.right, e);
    }

    public final float b() {
        boolean z = this.o;
        mm mmVar = this.e;
        if (z) {
            return 1.0f - mmVar.e(false, 1.0f);
        }
        if (this.n) {
            return mmVar.e(false, 1.0f);
        }
        return 1.0f;
    }

    public final void c(String str) {
        mob mobVar = new mob(str, 11.0f, hl.o());
        mobVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mobVar.a();
        this.l = mobVar;
    }

    public final void d(int i, int i2, int i3) {
        ps8 ps8Var = this.y;
        if (i != 0) {
            p59 p59Var = new p59(i, hl.M(56.0f), hl.M(56.0f), false, null);
            p59Var.M(ps8Var);
            p59Var.start();
            this.k = p59Var;
        } else {
            this.k = null;
        }
        this.i = i2 != 0 ? ps8Var.getResources().getDrawable(i2).mutate() : null;
        this.j = i3 != 0 ? ps8Var.getResources().getDrawable(i3).mutate() : null;
        p59 p59Var2 = this.k;
        Rect rect = this.h;
        if (p59Var2 != null) {
            p59Var2.setBounds(rect);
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

    public ms8(ps8 ps8Var) {
        this.y = ps8Var;
        this.b = new w41(ps8Var);
        this.e = new mm(ps8Var, 0L, 250L, v43.f);
    }
}
