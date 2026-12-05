// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nia b;

    public /* synthetic */ cia(nia niaVar, byte b) {
        this.a = b;
        this.b = niaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nia niaVar = this.b;
        switch (b) {
            case 0:
                niaVar.c0();
                break;
            case 1:
                l11.u(niaVar.getParentActivity(), ag6.M0(2131752111, null));
                break;
            default:
                niaVar.c.g3.O(true);
                break;
        }
    }
}
