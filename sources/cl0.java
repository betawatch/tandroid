// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class cl0 implements bl0 {
    public final trb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public cl0(trb trbVar, int i, float f) {
        this.n = -1;
        this.r = vsb.b;
        this.a = trbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // bl0
    public final float B0() {
        if (b()) {
            return hl.O(1.0f);
        }
        return -1.0f;
    }

    @Override // bl0
    public final float D0() {
        if (b()) {
            return hl.O(2.25f);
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
        if (!b() || Color.alpha(xrb.v0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    public final void a() {
        if (this.r != vsb.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && xrb.g1(this.a);
    }

    public boolean c() {
        return hl.B(xrb.v0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = vsb.b;
        this.d = xrb.p1(this.c, xrb.v0(this.b, this.a));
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
    public final float m1() {
        return hl.O(0.6f);
    }

    @Override // bl0
    public final int p0() {
        if (b()) {
            return xrb.v0(this.n, this.a);
        }
        return 0;
    }

    @Override // bl0
    public final int p1() {
        if (b()) {
            return xrb.v0(xrb.ya, this.a);
        }
        return 0;
    }

    @Override // bl0
    public int x0() {
        a();
        if (!b() || Color.alpha(xrb.v0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // bl0
    public int x1() {
        a();
        return b() ? xrb.v0(xrb.xa, this.a) : this.e;
    }

    public cl0(int i, trb trbVar) {
        this(trbVar, i, oa6.e(262144) ? 0.85f : 0.76f);
    }
}
