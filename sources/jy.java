// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
    public final void a(nub nubVar, nub nubVar2, int i) {
        String.valueOf(this.a);
        n54 n54Var = i == 1 ? new n54((byte) 0) : new n54((byte) 3);
        pp6 pp6Var = (pp6) nubVar.f;
        while (pp6Var != null && pp6Var != nubVar2) {
            pp6 pp6Var2 = (pp6) pp6Var.f;
            n54Var.b(pp6Var);
            pp6Var = pp6Var2;
        }
        n54Var.g();
        pp6 pp6Var3 = (pp6) nubVar.f;
        n54Var.f = pp6Var3;
        if (pp6Var3 != null) {
            pp6Var3.e = n54Var;
        }
        n54Var.e = nubVar;
        nubVar.f = n54Var;
        pp6 pp6Var4 = (pp6) nubVar.b;
        n54Var.b = pp6Var4;
        if (((pp6) n54Var.f) == null) {
            pp6Var4.d = n54Var;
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
