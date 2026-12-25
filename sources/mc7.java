// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mc7 extends lbc {
    public final lbc e;
    public final o06 f;
    public final o06 g;

    public mc7(lbc lbcVar, o06 o06Var, o06 o06Var2) {
        this.e = lbcVar;
        this.f = o06Var;
        this.g = o06Var2;
    }

    @Override // lbc
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // lbc
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        lbc lbcVar = this.e;
        return (!z || (obj2 = ((yp9) this.g).n.get(obj)) == null) ? lbcVar.b(obj) : lbcVar.b(obj2);
    }

    @Override // lbc
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // lbc
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // lbc
    public final ibc f(int i, ibc ibcVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, ibcVar, z);
        if (z) {
            Object obj = ibcVar.a;
            o06 o06Var = this.g;
            if (obj != null && (str2 = (String) o06Var.get(obj)) != null) {
                ibcVar.a = str2;
            }
            Object obj2 = ibcVar.b;
            if (obj2 != null && (str = (String) o06Var.get(obj2)) != null) {
                ibcVar.b = str;
            }
        }
        return ibcVar;
    }

    @Override // lbc
    public final int h() {
        return this.e.h();
    }

    @Override // lbc
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // lbc
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // lbc
    public final kbc m(int i, kbc kbcVar, long j) {
        String str;
        this.e.m(i, kbcVar, j);
        Object obj = kbcVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            kbcVar.a = str;
        }
        return kbcVar;
    }

    @Override // lbc
    public final int o() {
        return this.e.o();
    }
}
