// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class km0 implements jm0 {
    public final ayb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public km0(ayb aybVar, int i, float f) {
        this.n = -1;
        this.r = gzb.b;
        this.a = aybVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // jm0
    public int A0() {
        a();
        if (!b() || Color.alpha(eyb.u0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // jm0
    public final float J0() {
        if (b()) {
            return bm.O(1.0f);
        }
        return -1.0f;
    }

    @Override // jm0
    public final float K0() {
        if (b()) {
            return bm.O(2.25f);
        }
        return -1.0f;
    }

    @Override // jm0
    public int K1() {
        a();
        return this.d;
    }

    @Override // jm0
    public int M() {
        a();
        if (!b() || Color.alpha(eyb.u0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    public final void a() {
        if (this.r != gzb.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && eyb.g1(this.a);
    }

    public boolean c() {
        return bm.B(eyb.u0(this.b, this.a)) < 0.721f;
    }

    @Override // jm0
    public final float c1() {
        return bm.O(0.6f);
    }

    public final void d() {
        this.r = gzb.b;
        this.d = eyb.p1(this.c, eyb.u0(this.b, this.a));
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

    @Override // jm0
    public final int g1() {
        if (b()) {
            return eyb.u0(eyb.sa, this.a);
        }
        return 0;
    }

    @Override // jm0
    public int h1() {
        a();
        return b() ? eyb.u0(eyb.ra, this.a) : this.e;
    }

    @Override // jm0
    public final int j0() {
        if (b()) {
            return eyb.u0(this.n, this.a);
        }
        return 0;
    }

    public km0(int i, ayb aybVar) {
        this(aybVar, i, ze6.e(262144) ? 0.85f : 0.76f);
    }
}
