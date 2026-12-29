// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class job extends lob {
    public final lob c;
    public final lob d;
    public final double[] e;
    public final lob[] f;

    public job(lob lobVar, lob lobVar2, double[] dArr, lob[] lobVarArr) {
        this.c = lobVar;
        this.d = lobVar2;
        this.e = dArr;
        this.f = lobVarArr;
    }

    @Override // lob
    public final Object c(m25 m25Var) {
        float f = lob.f(this.c.c(m25Var), 0.0f);
        lob lobVar = this.d;
        int i = 0;
        while (true) {
            double[] dArr = this.e;
            if (i >= dArr.length || f < dArr[i]) {
                break;
            }
            lobVar = this.f[i];
            i++;
        }
        return lobVar.c(m25Var);
    }
}
