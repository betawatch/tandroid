// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class cm0 implements bm0 {
    public final wqb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public cm0(wqb wqbVar, int i, float f) {
        this.n = -1;
        this.r = asb.b;
        this.a = wqbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // bm0
    public final float B0() {
        if (b()) {
            return hm.N(1.0f);
        }
        return -1.0f;
    }

    @Override // bm0
    public final float D0() {
        if (b()) {
            return hm.N(2.25f);
        }
        return -1.0f;
    }

    @Override // bm0
    public int Q1() {
        a();
        return this.d;
    }

    @Override // bm0
    public int X() {
        a();
        if (!b() || Color.alpha(brb.v0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    public final void a() {
        if (this.r != asb.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && brb.g1(this.a);
    }

    public boolean c() {
        return hm.B(brb.v0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = asb.b;
        this.d = brb.p1(this.c, brb.v0(this.b, this.a));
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

    @Override // bm0
    public final float m1() {
        return hm.N(0.6f);
    }

    @Override // bm0
    public final int p0() {
        if (b()) {
            return brb.v0(this.n, this.a);
        }
        return 0;
    }

    @Override // bm0
    public final int p1() {
        if (b()) {
            return brb.v0(brb.ya, this.a);
        }
        return 0;
    }

    @Override // bm0
    public int x0() {
        a();
        if (!b() || Color.alpha(brb.v0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // bm0
    public int x1() {
        a();
        return b() ? brb.v0(brb.xa, this.a) : this.e;
    }

    public cm0(int i, wqb wqbVar) {
        this(wqbVar, i, ga6.e(262144) ? 0.85f : 0.76f);
    }
}
