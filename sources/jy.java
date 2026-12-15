// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
    public final void a(uub uubVar, uub uubVar2, int i) {
        String.valueOf(this.a);
        p54 p54Var = i == 1 ? new p54((byte) 0) : new p54((byte) 3);
        rp6 rp6Var = (rp6) uubVar.f;
        while (rp6Var != null && rp6Var != uubVar2) {
            rp6 rp6Var2 = (rp6) rp6Var.f;
            p54Var.b(rp6Var);
            rp6Var = rp6Var2;
        }
        p54Var.g();
        rp6 rp6Var3 = (rp6) uubVar.f;
        p54Var.f = rp6Var3;
        if (rp6Var3 != null) {
            rp6Var3.e = p54Var;
        }
        p54Var.e = uubVar;
        uubVar.f = p54Var;
        rp6 rp6Var4 = (rp6) uubVar.b;
        p54Var.b = rp6Var4;
        if (((rp6) p54Var.f) == null) {
            rp6Var4.d = p54Var;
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
