// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class jm0 implements im0 {
    public final iwb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public jm0(iwb iwbVar, int i, float f) {
        this.n = -1;
        this.r = lxb.b;
        this.a = iwbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // im0
    public int C0() {
        a();
        if (!b() || Color.alpha(nwb.w0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // im0
    public int E1() {
        a();
        return b() ? nwb.w0(nwb.xa, this.a) : this.e;
    }

    @Override // im0
    public final float G0() {
        if (b()) {
            return bm.O(1.0f);
        }
        return -1.0f;
    }

    @Override // im0
    public final float I0() {
        if (b()) {
            return bm.O(2.25f);
        }
        return -1.0f;
    }

    @Override // im0
    public int U() {
        a();
        if (!b() || Color.alpha(nwb.w0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    @Override // im0
    public int Z1() {
        a();
        return this.d;
    }

    public final void a() {
        if (this.r != lxb.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && nwb.i1(this.a);
    }

    public boolean c() {
        return bm.B(nwb.w0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = lxb.b;
        this.d = nwb.r1(this.c, nwb.w0(this.b, this.a));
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

    @Override // im0
    public final int p0() {
        if (b()) {
            return nwb.w0(this.n, this.a);
        }
        return 0;
    }

    @Override // im0
    public final float q1() {
        return bm.O(0.6f);
    }

    @Override // im0
    public final int r1() {
        if (b()) {
            return nwb.w0(nwb.ya, this.a);
        }
        return 0;
    }

    public jm0(int i, iwb iwbVar) {
        this(iwbVar, i, be6.e(262144) ? 0.85f : 0.76f);
    }
}
