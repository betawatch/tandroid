// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class dyb extends gyb {
    public final gyb c;
    public final Object[][] d;
    public final gyb[] e;
    public final gyb f;

    public dyb(gyb gybVar, Object[][] objArr, gyb[] gybVarArr, gyb gybVar2) {
        this.c = gybVar;
        this.d = objArr;
        this.e = gybVarArr;
        this.f = gybVar2;
    }

    @Override // gyb
    public final Object c(s65 s65Var) {
        Object c = this.c.c(s65Var);
        if (c != null) {
            int i = 0;
            while (true) {
                Object[][] objArr = this.d;
                if (i >= objArr.length) {
                    break;
                }
                for (Object obj : objArr[i]) {
                    if (gyb.b(c, obj)) {
                        return this.e[i].c(s65Var);
                    }
                }
                i++;
            }
        }
        return this.f.c(s65Var);
    }
}
