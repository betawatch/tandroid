// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nk7 implements mv3 {
    public final i18 a;
    public final ok7 b;
    public final String c;
    public final int d;
    public final String e;
    public v5c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public nk7(String str, int i, String str2) {
        i18 i18Var = new i18(4);
        this.a = i18Var;
        i18Var.a[0] = -1;
        this.b = new ok7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // mv3
    public final void b(i18 i18Var) {
        this.f.getClass();
        while (i18Var.a() > 0) {
            byte b = this.h;
            i18 i18Var2 = this.a;
            if (b == 0) {
                byte[] bArr = i18Var.a;
                int i = i18Var.b;
                int i2 = i18Var.c;
                while (true) {
                    if (i >= i2) {
                        i18Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        i18Var.N(i + 1);
                        this.k = false;
                        i18Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(i18Var.a(), 4 - this.i);
                i18Var.k(this.i, min, i18Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    i18Var2.N(0);
                    int m = i18Var2.m();
                    ok7 ok7Var = this.b;
                    if (ok7Var.a(m)) {
                        this.m = ok7Var.c;
                        if (!this.j) {
                            this.l = (ok7Var.g * 1000000) / ok7Var.d;
                            mp4 mp4Var = new mp4();
                            mp4Var.a = this.g;
                            mp4Var.r = oi7.n(this.e);
                            mp4Var.s = oi7.n(ok7Var.b);
                            mp4Var.t = TLObject.FLAG_12;
                            mp4Var.M = ok7Var.e;
                            mp4Var.O = ok7Var.d;
                            mp4Var.d = this.c;
                            mp4Var.f = this.d;
                            this.f.g(new np4(mp4Var));
                            this.j = true;
                        }
                        i18Var2.N(0);
                        this.f.e(4, i18Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    llb.c();
                    return;
                }
                int min2 = Math.min(i18Var.a(), this.m - this.i);
                this.f.e(min2, i18Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    u0f.p(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // mv3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // mv3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // mv3
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.g = iacVar.e;
        iacVar.b();
        this.f = r84Var.e0(iacVar.d, 1);
    }

    @Override // mv3
    public final void e() {
    }

    @Override // mv3
    public final void f() {
    }
}
