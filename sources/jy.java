// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jy implements hh3 {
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

    @Override // hh3
    public final void a(exb exbVar, exb exbVar2, int i) {
        String.valueOf(this.a);
        o54 o54Var = i == 1 ? new o54((byte) 0) : new o54((byte) 3);
        jq6 jq6Var = (jq6) exbVar.f;
        while (jq6Var != null && jq6Var != exbVar2) {
            jq6 jq6Var2 = (jq6) jq6Var.f;
            o54Var.b(jq6Var);
            jq6Var = jq6Var2;
        }
        o54Var.g();
        jq6 jq6Var3 = (jq6) exbVar.f;
        o54Var.f = jq6Var3;
        if (jq6Var3 != null) {
            jq6Var3.e = o54Var;
        }
        o54Var.e = exbVar;
        exbVar.f = o54Var;
        jq6 jq6Var4 = (jq6) exbVar.b;
        o54Var.b = jq6Var4;
        if (((jq6) o54Var.f) == null) {
            jq6Var4.d = o54Var;
        }
    }

    @Override // hh3
    public final char b() {
        return this.a;
    }

    @Override // hh3
    public final int c() {
        return 1;
    }

    @Override // hh3
    public final int d(gh3 gh3Var, gh3 gh3Var2) {
        if (gh3Var.d || gh3Var2.c) {
            int i = gh3Var2.h;
            if (i % 3 != 0 && (gh3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (gh3Var.g < 2 || gh3Var2.g < 2) ? 1 : 2;
    }

    @Override // hh3
    public final char e() {
        return this.a;
    }

    public jy(char c) {
        this.a = c;
    }
}
