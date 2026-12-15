// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class epa implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsa b;

    public /* synthetic */ epa(nsa nsaVar, byte b) {
        this.a = b;
        this.b = nsaVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        ty9 ty9Var;
        byte b = this.a;
        nsa nsaVar = this.b;
        sfb sfbVar = (sfb) obj;
        switch (b) {
            case 0:
                nsaVar.getClass();
                ty9Var = new ty9(nsaVar, sfbVar, (byte) 28);
                break;
            default:
                int[] iArr = nsa.y2;
                ty9Var = new ty9(nsaVar, sfbVar, (byte) 28);
                break;
        }
        bm.g3(ty9Var, 100L);
    }
}
