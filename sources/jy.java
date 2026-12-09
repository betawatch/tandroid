// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jy implements zg3 {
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

    @Override // zg3
    public final void a(etb etbVar, etb etbVar2, int i) {
        String.valueOf(this.a);
        b54 b54Var = i == 1 ? new b54((byte) 0) : new b54((byte) 3);
        vo6 vo6Var = (vo6) etbVar.f;
        while (vo6Var != null && vo6Var != etbVar2) {
            vo6 vo6Var2 = (vo6) vo6Var.f;
            b54Var.b(vo6Var);
            vo6Var = vo6Var2;
        }
        b54Var.g();
        vo6 vo6Var3 = (vo6) etbVar.f;
        b54Var.f = vo6Var3;
        if (vo6Var3 != null) {
            vo6Var3.e = b54Var;
        }
        b54Var.e = etbVar;
        etbVar.f = b54Var;
        vo6 vo6Var4 = (vo6) etbVar.b;
        b54Var.b = vo6Var4;
        if (((vo6) b54Var.f) == null) {
            vo6Var4.d = b54Var;
        }
    }

    @Override // zg3
    public final char b() {
        return this.a;
    }

    @Override // zg3
    public final int c() {
        return 1;
    }

    @Override // zg3
    public final int d(yg3 yg3Var, yg3 yg3Var2) {
        if (yg3Var.d || yg3Var2.c) {
            int i = yg3Var2.h;
            if (i % 3 != 0 && (yg3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (yg3Var.g < 2 || yg3Var2.g < 2) ? 1 : 2;
    }

    @Override // zg3
    public final char e() {
        return this.a;
    }

    public jy(char c) {
        this.a = c;
    }
}
