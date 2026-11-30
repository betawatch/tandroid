// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class eqa implements p84 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public r84 f;
    public v5c g;

    public eqa(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // p84
    public final int b(q84 q84Var, w11 w11Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            llb.c();
            return 0;
        }
        v5c v5cVar = this.g;
        v5cVar.getClass();
        int f = v5cVar.f(q84Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        int i = this.b;
        int i2 = this.a;
        u0f.p((i2 == -1 || i == -1) ? false : true);
        i18 i18Var = new i18(i);
        ((ob3) q84Var).d(i18Var.a, 0, i, false);
        return i18Var.H() == i2;
    }

    @Override // p84
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.f = r84Var;
        v5c e0 = r84Var.e0(1024, 4);
        this.g = e0;
        mp4 mp4Var = new mp4();
        String str = this.c;
        mp4Var.r = oi7.n(str);
        mp4Var.s = oi7.n(str);
        irb.w(mp4Var, e0);
        this.f.C();
        this.f.m0(new gqa());
        this.e = (byte) 1;
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
