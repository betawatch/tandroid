// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oy implements zj3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public oy(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // zj3
    public final void a(z2c z2cVar, z2c z2cVar2, int i) {
        String.valueOf(this.a);
        j84 j84Var = i == 1 ? new j84((byte) 0) : new j84((byte) 3);
        bv6 bv6Var = (bv6) z2cVar.f;
        while (bv6Var != null && bv6Var != z2cVar2) {
            bv6 bv6Var2 = (bv6) bv6Var.f;
            j84Var.b(bv6Var);
            bv6Var = bv6Var2;
        }
        j84Var.g();
        bv6 bv6Var3 = (bv6) z2cVar.f;
        j84Var.f = bv6Var3;
        if (bv6Var3 != null) {
            bv6Var3.e = j84Var;
        }
        j84Var.e = z2cVar;
        z2cVar.f = j84Var;
        bv6 bv6Var4 = (bv6) z2cVar.b;
        j84Var.b = bv6Var4;
        if (((bv6) j84Var.f) == null) {
            bv6Var4.d = j84Var;
        }
    }

    @Override // zj3
    public final char b() {
        return this.a;
    }

    @Override // zj3
    public final int c() {
        return 1;
    }

    @Override // zj3
    public final int d(yj3 yj3Var, yj3 yj3Var2) {
        if (yj3Var.d || yj3Var2.c) {
            int i = yj3Var2.h;
            if (i % 3 != 0 && (yj3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (yj3Var.g < 2 || yj3Var2.g < 2) ? 1 : 2;
    }

    @Override // zj3
    public final char e() {
        return this.a;
    }

    public oy(char c) {
        this.a = c;
    }
}
