// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class px8 {
    public byte a;
    public final e61 b;
    public final gn e;
    public Drawable i;
    public Drawable j;
    public ab9 k;
    public mub l;
    public lh6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final /* synthetic */ sx8 y;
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

    public px8(sx8 sx8Var, qx8 qx8Var) {
        this.y = sx8Var;
        this.b = new e61(sx8Var);
        this.e = new gn(sx8Var, 0L, 250L, f73.f);
        d(0, qx8Var.b, qx8Var.c);
        c(fi6.M0(qx8Var.a, null));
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
        mub mubVar = new mub(str, 11.0f, bm.o());
        mubVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mubVar.a();
        this.l = mubVar;
    }

    public final void d(int i, int i2, int i3) {
        sx8 sx8Var = this.y;
        if (i != 0) {
            ab9 ab9Var = new ab9(i, bm.M(56.0f), bm.M(56.0f), false, null);
            ab9Var.N(sx8Var);
            ab9Var.start();
            this.k = ab9Var;
        } else {
            this.k = null;
        }
        this.i = i2 != 0 ? sx8Var.getResources().getDrawable(i2).mutate() : null;
        this.j = i3 != 0 ? sx8Var.getResources().getDrawable(i3).mutate() : null;
        ab9 ab9Var2 = this.k;
        Rect rect = this.h;
        if (ab9Var2 != null) {
            ab9Var2.setBounds(rect);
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

    public px8(sx8 sx8Var) {
        this.y = sx8Var;
        this.b = new e61(sx8Var);
        this.e = new gn(sx8Var, 0L, 250L, f73.f);
    }
}
