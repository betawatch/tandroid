// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bwa extends dqb implements hw4 {
    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new bwa(2, qz2Var);
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        bwa bwaVar = (bwa) create((lq4) obj, (qz2) obj2);
        ojc ojcVar = ojc.a;
        bwaVar.invokeSuspend(ojcVar);
        return ojcVar;
    }
}
