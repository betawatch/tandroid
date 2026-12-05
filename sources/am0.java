// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class am0 implements zl0 {
    public final hvb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public am0(hvb hvbVar, int i, float f) {
        this.n = -1;
        this.r = jwb.b;
        this.a = hvbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // zl0
    public final float C0() {
        if (b()) {
            return pl.O(2.25f);
        }
        return -1.0f;
    }

    @Override // zl0
    public int Q1() {
        a();
        return this.d;
    }

    @Override // zl0
    public int V() {
        a();
        if (!b() || Color.alpha(lvb.v0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    public final void a() {
        if (this.r != jwb.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && lvb.g1(this.a);
    }

    public boolean c() {
        return pl.B(lvb.v0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = jwb.b;
        this.d = lvb.p1(this.c, lvb.v0(this.b, this.a));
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

    @Override // zl0
    public final int m0() {
        if (b()) {
            return lvb.v0(this.n, this.a);
        }
        return 0;
    }

    @Override // zl0
    public final float n1() {
        return pl.O(0.6f);
    }

    @Override // zl0
    public final int q1() {
        if (b()) {
            return lvb.v0(lvb.ya, this.a);
        }
        return 0;
    }

    @Override // zl0
    public int t1() {
        a();
        return b() ? lvb.v0(lvb.xa, this.a) : this.e;
    }

    @Override // zl0
    public int w0() {
        a();
        if (!b() || Color.alpha(lvb.v0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // zl0
    public final float x0() {
        if (b()) {
            return pl.O(1.0f);
        }
        return -1.0f;
    }

    public am0(int i, hvb hvbVar) {
        this(hvbVar, i, rc6.e(262144) ? 0.85f : 0.76f);
    }
}
