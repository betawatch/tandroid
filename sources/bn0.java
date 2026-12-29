// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class bn0 implements an0 {
    public final ule a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public bn0(float f, int i, ule uleVar) {
        this.n = -1;
        this.r = ane.b;
        this.a = uleVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // an0
    public int D0() {
        if (b()) {
            return yle.u0(this.n, this.a);
        }
        return 0;
    }

    @Override // an0
    public int N1() {
        a();
        return b() ? yle.u0(yle.ra, this.a) : this.e;
    }

    @Override // an0
    public int O0() {
        a();
        if (!b() || Color.alpha(yle.u0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // an0
    public final float Q0() {
        if (b()) {
            return nm.O(1.0f);
        }
        return -1.0f;
    }

    @Override // an0
    public final float R0() {
        if (b()) {
            return nm.O(2.25f);
        }
        return -1.0f;
    }

    public final void a() {
        if (this.r != ane.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && yle.h1(this.a);
    }

    public boolean c() {
        return nm.B(yle.u0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = ane.b;
        this.d = yle.q1(this.c, yle.u0(this.b, this.a));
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

    @Override // an0
    public int k0() {
        a();
        if (!b() || Color.alpha(yle.u0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    @Override // an0
    public int l() {
        a();
        return this.d;
    }

    @Override // an0
    public final float u1() {
        return nm.O(0.6f);
    }

    @Override // an0
    public int v1() {
        if (b()) {
            return yle.u0(yle.sa, this.a);
        }
        return 0;
    }

    public bn0(int i, ule uleVar) {
        this(tuh.e(262144) ? 0.85f : 0.76f, i, uleVar);
    }
}
