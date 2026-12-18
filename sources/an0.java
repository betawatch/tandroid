// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class an0 implements zm0 {
    public final f6c a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public an0(float f, int i, f6c f6cVar) {
        this.n = -1;
        this.r = m7c.b;
        this.a = f6cVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // zm0
    public int C1() {
        a();
        return b() ? j6c.u0(j6c.ra, this.a) : this.e;
    }

    @Override // zm0
    public int G0() {
        a();
        if (!b() || Color.alpha(j6c.u0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // zm0
    public final float J0() {
        if (b()) {
            return cm.O(1.0f);
        }
        return -1.0f;
    }

    @Override // zm0
    public final float K0() {
        if (b()) {
            return cm.O(2.25f);
        }
        return -1.0f;
    }

    @Override // zm0
    public int O() {
        a();
        if (!b() || Color.alpha(j6c.u0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    public final void a() {
        if (this.r != m7c.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && j6c.g1(this.a);
    }

    public boolean c() {
        return cm.B(j6c.u0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = m7c.b;
        this.d = j6c.p1(this.c, j6c.u0(this.b, this.a));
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

    @Override // zm0
    public int j() {
        a();
        return this.d;
    }

    @Override // zm0
    public final float n1() {
        return cm.O(0.6f);
    }

    @Override // zm0
    public final int o1() {
        if (b()) {
            return j6c.u0(j6c.sa, this.a);
        }
        return 0;
    }

    @Override // zm0
    public final int z0() {
        if (b()) {
            return j6c.u0(this.n, this.a);
        }
        return 0;
    }

    public an0(int i, f6c f6cVar) {
        this(fk6.e(262144) ? 0.85f : 0.76f, i, f6cVar);
    }
}
