// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h4 implements e84 {
    public final i4 a = new i4("audio/ac3");
    public final r18 b = new r18(2786);
    public boolean c;

    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        r18 r18Var = this.b;
        int read = ((ab3) f84Var).read(r18Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        r18Var.N(0);
        r18Var.M(read);
        boolean z = this.c;
        i4 i4Var = this.a;
        if (!z) {
            i4Var.o = 0L;
            this.c = true;
        }
        i4Var.a(r18Var);
        return 0;
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        ab3 ab3Var;
        int a;
        r18 r18Var = new r18(10);
        int i = 0;
        while (true) {
            ab3Var = (ab3) f84Var;
            ab3Var.j(r18Var.a, 0, 10, false);
            r18Var.N(0);
            if (r18Var.D() != 4801587) {
                break;
            }
            r18Var.O(3);
            int z = r18Var.z();
            i += z + 10;
            ab3Var.a(z, false);
        }
        ab3Var.f = 0;
        ab3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            ab3Var.j(r18Var.a, 0, 6, false);
            r18Var.N(0);
            if (r18Var.H() != 2935) {
                ab3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                ab3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = r18Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = le3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                ab3Var.a(a - 6, false);
            }
        }
        return false;
    }

    @Override // e84
    public final void d(long j, long j2) {
        this.c = false;
        this.a.b();
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.a.f(g84Var, new ldf(0, 1));
        g84Var.J0();
        g84Var.I1(new je0(-9223372036854775807L));
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
