// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class jm0 implements im0 {
    public final k0c a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public jm0(float f, int i, k0c k0cVar) {
        this.n = -1;
        this.r = r1c.b;
        this.a = k0cVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // im0
    public int H0() {
        if (b()) {
            return p0c.u0(this.n, this.a);
        }
        return 0;
    }

    @Override // im0
    public int P0() {
        a();
        if (!b() || Color.alpha(p0c.u0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // im0
    public int P1() {
        a();
        return b() ? p0c.u0(p0c.ra, this.a) : this.e;
    }

    @Override // im0
    public final float S0() {
        if (b()) {
            return bm.O(1.0f);
        }
        return -1.0f;
    }

    @Override // im0
    public final float T0() {
        if (b()) {
            return bm.O(2.25f);
        }
        return -1.0f;
    }

    public final void a() {
        if (this.r != r1c.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && p0c.g1(this.a);
    }

    public boolean c() {
        return bm.B(p0c.u0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = r1c.b;
        this.d = p0c.p1(this.c, p0c.u0(this.b, this.a));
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

    @Override // im0
    public int j() {
        a();
        return this.d;
    }

    @Override // im0
    public int r0() {
        a();
        if (!b() || Color.alpha(p0c.u0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    @Override // im0
    public final float x1() {
        return bm.O(0.6f);
    }

    @Override // im0
    public int y1() {
        if (b()) {
            return p0c.u0(p0c.sa, this.a);
        }
        return 0;
    }

    public jm0(int i, k0c k0cVar) {
        this(nf6.e(262144) ? 0.85f : 0.76f, i, k0cVar);
    }
}
