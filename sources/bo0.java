// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class bo0 implements ao0 {
    public final h8c a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public bo0(float f, int i, h8c h8cVar) {
        this.n = -1;
        this.r = n9c.b;
        this.a = h8cVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // ao0
    public int B1() {
        a();
        return b() ? l8c.u0(l8c.ra, this.a) : this.e;
    }

    @Override // ao0
    public int F0() {
        a();
        if (!b() || Color.alpha(l8c.u0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // ao0
    public final float J0() {
        if (b()) {
            return cn.O(1.0f);
        }
        return -1.0f;
    }

    @Override // ao0
    public final float K0() {
        if (b()) {
            return cn.O(2.25f);
        }
        return -1.0f;
    }

    public final void a() {
        if (this.r != n9c.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && l8c.h1(this.a);
    }

    public boolean c() {
        return cn.B(l8c.u0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = n9c.b;
        this.d = l8c.q1(this.c, l8c.u0(this.b, this.a));
        if (c()) {
            this.f = 687865855;
            this.h = 352321535;
            this.e = 0;
        } else {
            this.f = -1;
            this.h = -1;
            this.e = TLObject.FLAG_29;
        }
    }

    @Override // ao0
    public int i() {
        a();
        return this.d;
    }

    @Override // ao0
    public int k0() {
        a();
        if (!b() || Color.alpha(l8c.u0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    @Override // ao0
    public final float l1() {
        return cn.O(0.6f);
    }

    @Override // ao0
    public int m1() {
        if (b()) {
            return l8c.u0(l8c.sa, this.a);
        }
        return 0;
    }

    @Override // ao0
    public int y0() {
        if (b()) {
            return l8c.u0(this.n, this.a);
        }
        return 0;
    }

    public bo0(int i, h8c h8cVar) {
        this(ol6.e(262144) ? 0.85f : 0.76f, i, h8cVar);
    }
}
