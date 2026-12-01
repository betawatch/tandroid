// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class nl0 implements ml0 {
    public final ysb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public nl0(ysb ysbVar, int i, float f) {
        this.n = -1;
        this.r = aub.b;
        this.a = ysbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // ml0
    public int K1() {
        a();
        return this.d;
    }

    @Override // ml0
    public int V() {
        a();
        if (!b() || Color.alpha(ctb.v0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    public final void a() {
        if (this.r != aub.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && ctb.g1(this.a);
    }

    public boolean c() {
        return gl.B(ctb.v0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = aub.b;
        this.d = ctb.p1(this.c, ctb.v0(this.b, this.a));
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

    @Override // ml0
    public final int g0() {
        if (b()) {
            return ctb.v0(this.n, this.a);
        }
        return 0;
    }

    @Override // ml0
    public final float g1() {
        return gl.O(0.6f);
    }

    @Override // ml0
    public final int h1() {
        if (b()) {
            return ctb.v0(ctb.ya, this.a);
        }
        return 0;
    }

    @Override // ml0
    public int r1() {
        a();
        return b() ? ctb.v0(ctb.xa, this.a) : this.e;
    }

    @Override // ml0
    public int u0() {
        a();
        if (!b() || Color.alpha(ctb.v0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // ml0
    public final float w0() {
        if (b()) {
            return gl.O(1.0f);
        }
        return -1.0f;
    }

    @Override // ml0
    public final float y0() {
        if (b()) {
            return gl.O(2.25f);
        }
        return -1.0f;
    }

    public nl0(int i, ysb ysbVar) {
        this(ysbVar, i, mb6.e(262144) ? 0.85f : 0.76f);
    }
}
