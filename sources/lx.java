// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lx implements ye3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lx(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // ye3
    public final void a(fnb fnbVar, fnb fnbVar2, int i) {
        String.valueOf(this.a);
        y24 y24Var = i == 1 ? new y24((byte) 0) : new y24((byte) 3);
        dk6 dk6Var = (dk6) fnbVar.f;
        while (dk6Var != null && dk6Var != fnbVar2) {
            dk6 dk6Var2 = (dk6) dk6Var.f;
            y24Var.b(dk6Var);
            dk6Var = dk6Var2;
        }
        y24Var.g();
        dk6 dk6Var3 = (dk6) fnbVar.f;
        y24Var.f = dk6Var3;
        if (dk6Var3 != null) {
            dk6Var3.e = y24Var;
        }
        y24Var.e = fnbVar;
        fnbVar.f = y24Var;
        dk6 dk6Var4 = (dk6) fnbVar.b;
        y24Var.b = dk6Var4;
        if (((dk6) y24Var.f) == null) {
            dk6Var4.d = y24Var;
        }
    }

    @Override // ye3
    public final char b() {
        return this.a;
    }

    @Override // ye3
    public final int c() {
        return 1;
    }

    @Override // ye3
    public final int d(xe3 xe3Var, xe3 xe3Var2) {
        if (xe3Var.d || xe3Var2.c) {
            int i = xe3Var2.h;
            if (i % 3 != 0 && (xe3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (xe3Var.g < 2 || xe3Var2.g < 2) ? 1 : 2;
    }

    @Override // ye3
    public final char e() {
        return this.a;
    }

    public lx(char c) {
        this.a = c;
    }
}
