// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class cwb extends fwb {
    public final fwb c;
    public final Object[][] d;
    public final fwb[] e;
    public final fwb f;

    public cwb(fwb fwbVar, Object[][] objArr, fwb[] fwbVarArr, fwb fwbVar2) {
        this.c = fwbVar;
        this.d = objArr;
        this.e = fwbVarArr;
        this.f = fwbVar2;
    }

    @Override // fwb
    public final Object c(l55 l55Var) {
        Object c = this.c.c(l55Var);
        if (c != null) {
            int i = 0;
            while (true) {
                Object[][] objArr = this.d;
                if (i >= objArr.length) {
                    break;
                }
                for (Object obj : objArr[i]) {
                    if (fwb.b(c, obj)) {
                        return this.e[i].c(l55Var);
                    }
                }
                i++;
            }
        }
        return this.f.c(l55Var);
    }
}
