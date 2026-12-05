// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ me(byte b, fkc fkcVar, boolean[] zArr) {
        this.a = b;
        this.b = fkcVar;
        this.c = zArr;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                fkcVar.a(Boolean.TRUE);
                zArr[0] = true;
                qdVar.dismiss();
                break;
        }
    }
}
