// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ty implements jg3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ty(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // jg3
    public final void a(pre preVar, pre preVar2, int i) {
        String.valueOf(this.a);
        x34 x34Var = i == 1 ? new x34((byte) 0) : new x34((byte) 3);
        an6 an6Var = (an6) preVar.f;
        while (an6Var != null && an6Var != preVar2) {
            an6 an6Var2 = (an6) an6Var.f;
            x34Var.b(an6Var);
            an6Var = an6Var2;
        }
        x34Var.g();
        an6 an6Var3 = (an6) preVar.f;
        x34Var.f = an6Var3;
        if (an6Var3 != null) {
            an6Var3.e = x34Var;
        }
        x34Var.e = preVar;
        preVar.f = x34Var;
        an6 an6Var4 = (an6) preVar.b;
        x34Var.b = an6Var4;
        if (((an6) x34Var.f) == null) {
            an6Var4.d = x34Var;
        }
    }

    @Override // jg3
    public final char b() {
        return this.a;
    }

    @Override // jg3
    public final int c() {
        return 1;
    }

    @Override // jg3
    public final int d(ig3 ig3Var, ig3 ig3Var2) {
        if (ig3Var.d || ig3Var2.c) {
            int i = ig3Var2.h;
            if (i % 3 != 0 && (ig3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (ig3Var.g < 2 || ig3Var2.g < 2) ? 1 : 2;
    }

    @Override // jg3
    public final char e() {
        return this.a;
    }

    public ty(char c) {
        this.a = c;
    }
}
