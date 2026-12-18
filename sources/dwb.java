// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class dwb extends fwb {
    public final fwb c;
    public final fwb d;
    public final double[] e;
    public final fwb[] f;

    public dwb(fwb fwbVar, fwb fwbVar2, double[] dArr, fwb[] fwbVarArr) {
        this.c = fwbVar;
        this.d = fwbVar2;
        this.e = dArr;
        this.f = fwbVarArr;
    }

    @Override // fwb
    public final Object c(l55 l55Var) {
        float f = fwb.f(this.c.c(l55Var), 0.0f);
        fwb fwbVar = this.d;
        int i = 0;
        while (true) {
            double[] dArr = this.e;
            if (i >= dArr.length || f < dArr[i]) {
                break;
            }
            fwbVar = this.f[i];
            i++;
        }
        return fwbVar.c(l55Var);
    }
}
