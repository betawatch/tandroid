// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class sm0 implements rm0 {
    public final ave a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public sm0(float f, int i, ave aveVar) {
        this.n = -1;
        this.r = fwe.b;
        this.a = aveVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // rm0
    public final float M0() {
        if (b()) {
            return pm.O(1.0f);
        }
        return -1.0f;
    }

    @Override // rm0
    public final float N0() {
        if (b()) {
            return pm.O(2.25f);
        }
        return -1.0f;
    }

    @Override // rm0
    public final float R0() {
        return pm.O(0.6f);
    }

    @Override // rm0
    public int T() {
        a();
        if (!b() || Color.alpha(eve.u0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    public final void a() {
        if (this.r != fwe.b) {
            d();
        }
    }

    @Override // rm0
    public int a1() {
        if (b()) {
            return eve.u0(eve.sa, this.a);
        }
        return 0;
    }

    public final boolean b() {
        return this.n >= 0 && eve.h1(this.a);
    }

    public boolean c() {
        return pm.B(eve.u0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = fwe.b;
        this.d = eve.q1(this.c, eve.u0(this.b, this.a));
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

    @Override // rm0
    public int l0() {
        if (b()) {
            return eve.u0(this.n, this.a);
        }
        return 0;
    }

    @Override // rm0
    public int m() {
        a();
        return this.d;
    }

    @Override // rm0
    public int r0() {
        a();
        if (!b() || Color.alpha(eve.u0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // rm0
    public int w1() {
        a();
        return b() ? eve.u0(eve.ra, this.a) : this.e;
    }

    public sm0(int i, ave aveVar) {
        this(a3i.e(262144) ? 0.85f : 0.76f, i, aveVar);
    }
}
