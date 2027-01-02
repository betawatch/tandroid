// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class qbb extends tbb {
    public final tbb c;
    public final Object[][] d;
    public final tbb[] e;
    public final tbb f;

    public qbb(tbb tbbVar, Object[][] objArr, tbb[] tbbVarArr, tbb tbbVar2) {
        this.c = tbbVar;
        this.d = objArr;
        this.e = tbbVarArr;
        this.f = tbbVar2;
    }

    @Override // tbb
    public final Object c(by4 by4Var) {
        Object c = this.c.c(by4Var);
        if (c != null) {
            int i = 0;
            while (true) {
                Object[][] objArr = this.d;
                if (i >= objArr.length) {
                    break;
                }
                for (Object obj : objArr[i]) {
                    if (tbb.b(c, obj)) {
                        return this.e[i].c(by4Var);
                    }
                }
                i++;
            }
        }
        return this.f.c(by4Var);
    }
}
