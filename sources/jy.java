// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jy implements kh3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jy(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // kh3
    public final void a(yub yubVar, yub yubVar2, int i) {
        String.valueOf(this.a);
        q54 q54Var = i == 1 ? new q54((byte) 0) : new q54((byte) 3);
        up6 up6Var = (up6) yubVar.f;
        while (up6Var != null && up6Var != yubVar2) {
            up6 up6Var2 = (up6) up6Var.f;
            q54Var.b(up6Var);
            up6Var = up6Var2;
        }
        q54Var.g();
        up6 up6Var3 = (up6) yubVar.f;
        q54Var.f = up6Var3;
        if (up6Var3 != null) {
            up6Var3.e = q54Var;
        }
        q54Var.e = yubVar;
        yubVar.f = q54Var;
        up6 up6Var4 = (up6) yubVar.b;
        q54Var.b = up6Var4;
        if (((up6) q54Var.f) == null) {
            up6Var4.d = q54Var;
        }
    }

    @Override // kh3
    public final char b() {
        return this.a;
    }

    @Override // kh3
    public final int c() {
        return 1;
    }

    @Override // kh3
    public final int d(jh3 jh3Var, jh3 jh3Var2) {
        if (jh3Var.d || jh3Var2.c) {
            int i = jh3Var2.h;
            if (i % 3 != 0 && (jh3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (jh3Var.g < 2 || jh3Var2.g < 2) ? 1 : 2;
    }

    @Override // kh3
    public final char e() {
        return this.a;
    }

    public jy(char c) {
        this.a = c;
    }
}
