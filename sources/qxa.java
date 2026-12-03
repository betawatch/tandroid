// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qxa implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;

    public /* synthetic */ qxa(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.S1();
                break;
            case 1:
                ywc.O0(q0bVar.a, q0bVar.H0, q0bVar.getContext());
                break;
            default:
                q0bVar.S1();
                break;
        }
    }
}
