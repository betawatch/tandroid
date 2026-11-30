// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class cl0 implements bl0 {
    public final kqb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public cl0(kqb kqbVar, int i, float f) {
        this.n = -1;
        this.r = nrb.b;
        this.a = kqbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // bl0
    public final float B0() {
        if (b()) {
            return gl.O(1.0f);
        }
        return -1.0f;
    }

    @Override // bl0
    public final float D0() {
        if (b()) {
            return gl.O(2.25f);
        }
        return -1.0f;
    }

    @Override // bl0
    public int Q1() {
        a();
        return this.d;
    }

    @Override // bl0
    public int X() {
        a();
        if (!b() || Color.alpha(pqb.v0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    public final void a() {
        if (this.r != nrb.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && pqb.g1(this.a);
    }

    public boolean c() {
        return gl.B(pqb.v0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = nrb.b;
        this.d = pqb.p1(this.c, pqb.v0(this.b, this.a));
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

    @Override // bl0
    public final int m0() {
        if (b()) {
            return pqb.v0(this.n, this.a);
        }
        return 0;
    }

    @Override // bl0
    public final float m1() {
        return gl.O(0.6f);
    }

    @Override // bl0
    public final int o1() {
        if (b()) {
            return pqb.v0(pqb.ya, this.a);
        }
        return 0;
    }

    @Override // bl0
    public int x0() {
        a();
        if (!b() || Color.alpha(pqb.v0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // bl0
    public int x1() {
        a();
        return b() ? pqb.v0(pqb.xa, this.a) : this.e;
    }

    public cl0(int i, kqb kqbVar) {
        this(kqbVar, i, l96.e(262144) ? 0.85f : 0.76f);
    }
}
