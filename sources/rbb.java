// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class rbb extends tbb {
    public final tbb c;
    public final tbb d;
    public final double[] e;
    public final tbb[] f;

    public rbb(tbb tbbVar, tbb tbbVar2, double[] dArr, tbb[] tbbVarArr) {
        this.c = tbbVar;
        this.d = tbbVar2;
        this.e = dArr;
        this.f = tbbVarArr;
    }

    @Override // tbb
    public final Object c(by4 by4Var) {
        float f = tbb.f(this.c.c(by4Var), 0.0f);
        tbb tbbVar = this.d;
        int i = 0;
        while (true) {
            double[] dArr = this.e;
            if (i >= dArr.length || f < dArr[i]) {
                break;
            }
            tbbVar = this.f[i];
            i++;
        }
        return tbbVar.c(by4Var);
    }
}
