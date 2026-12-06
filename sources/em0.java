// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class em0 implements dm0 {
    public final nvb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public em0(nvb nvbVar, int i, float f) {
        this.n = -1;
        this.r = qwb.b;
        this.a = nvbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // dm0
    public int D0() {
        a();
        if (!b() || Color.alpha(svb.w0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // dm0
    public int D1() {
        a();
        return b() ? svb.w0(svb.xa, this.a) : this.e;
    }

    @Override // dm0
    public final float E0() {
        if (b()) {
            return ul.O(1.0f);
        }
        return -1.0f;
    }

    @Override // dm0
    public final float G0() {
        if (b()) {
            return ul.O(2.25f);
        }
        return -1.0f;
    }

    @Override // dm0
    public int U() {
        a();
        if (!b() || Color.alpha(svb.w0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    public final void a() {
        if (this.r != qwb.b) {
            d();
        }
    }

    @Override // dm0
    public int a2() {
        a();
        return this.d;
    }

    public final boolean b() {
        return this.n >= 0 && svb.i1(this.a);
    }

    public boolean c() {
        return ul.B(svb.w0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = qwb.b;
        this.d = svb.r1(this.c, svb.w0(this.b, this.a));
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

    @Override // dm0
    public final float q1() {
        return ul.O(0.6f);
    }

    @Override // dm0
    public final int r1() {
        if (b()) {
            return svb.w0(svb.ya, this.a);
        }
        return 0;
    }

    @Override // dm0
    public final int s0() {
        if (b()) {
            return svb.w0(this.n, this.a);
        }
        return 0;
    }

    public em0(int i, nvb nvbVar) {
        this(nvbVar, i, wc6.e(262144) ? 0.85f : 0.76f);
    }
}
