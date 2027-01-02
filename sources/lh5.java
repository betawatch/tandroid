// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lh5 implements e84 {
    public g84 b;
    public ab3 c;
    public mg2 d;
    public ui7 e;
    public int g;
    public long h;
    public int i;
    public final r18 a = new r18(16);
    public long j = -1;
    public byte f = 0;

    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        while (true) {
            byte b = this.f;
            if (b == 0) {
                int i = this.i;
                r18 r18Var = this.a;
                if (i == 0) {
                    if (!((ab3) f84Var).f(r18Var.a, 0, 8, true)) {
                        g84 g84Var = this.b;
                        g84Var.getClass();
                        g84Var.J0();
                        this.b.I1(new je0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    r18Var.N(0);
                    this.h = r18Var.C();
                    this.g = r18Var.m();
                }
                long j = this.h;
                if (j == 1) {
                    ((ab3) f84Var).f(r18Var.a, 8, 8, false);
                    this.i += 8;
                    j = r18Var.G();
                    this.h = j;
                }
                if (this.g == 1836086884) {
                    long j2 = ((ab3) f84Var).d;
                    this.j = j2;
                    long j3 = this.i;
                    ji7 ji7Var = new ji7(0L, j2 - j3, -9223372036854775807L, j2, j - j3);
                    g84 g84Var2 = this.b;
                    g84Var2.getClass();
                    p8f D1 = g84Var2.D1(1024, 4);
                    vo4 vo4Var = new vo4();
                    vo4Var.r = ch7.n("image/heic");
                    vo4Var.l = new tg7(ji7Var);
                    dja.s(vo4Var, D1);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            } else if (b == 1) {
                ((ab3) f84Var).h((int) (this.h - this.i), false);
                this.i = 0;
                this.f = (byte) 0;
            } else {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            return -1;
                        }
                        fce.a();
                        return 0;
                    }
                    if (this.d == null || f84Var != this.c) {
                        ab3 ab3Var = (ab3) f84Var;
                        this.c = ab3Var;
                        this.d = new mg2(ab3Var, this.j);
                    }
                    ui7 ui7Var = this.e;
                    ui7Var.getClass();
                    int b2 = ui7Var.b(this.d, y21Var);
                    if (b2 == 1) {
                        y21Var.a += this.j;
                    }
                    return b2;
                }
                if (this.e == null) {
                    this.e = new ui7(kcb.E, 8);
                }
                mg2 mg2Var = new mg2((ab3) f84Var, this.j);
                this.d = mg2Var;
                if (this.e.c(mg2Var)) {
                    ui7 ui7Var2 = this.e;
                    long j4 = this.j;
                    g84 g84Var3 = this.b;
                    g84Var3.getClass();
                    ui7Var2.f(new mg2(j4, g84Var3, (byte) 10));
                    this.f = (byte) 3;
                } else {
                    g84 g84Var4 = this.b;
                    g84Var4.getClass();
                    g84Var4.J0();
                    this.b.I1(new je0(-9223372036854775807L));
                    this.f = (byte) 4;
                }
            }
        }
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        return tyh.a((ab3) f84Var, true);
    }

    @Override // e84
    public final void d(long j, long j2) {
        if (j != 0) {
            if (this.f == 3) {
                ui7 ui7Var = this.e;
                ui7Var.getClass();
                ui7Var.d(j, j2);
                return;
            }
            return;
        }
        this.f = (byte) 0;
        this.i = 0;
        this.j = -1L;
        if (this.e != null) {
            this.e = null;
        }
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.b = g84Var;
    }

    @Override // e84
    public final void release() {
        ui7 ui7Var = this.e;
        if (ui7Var != null) {
            ui7Var.getClass();
            this.e = null;
        }
    }

    @Override // e84
    public final e84 a() {
        return this;
    }
}
