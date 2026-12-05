// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eza implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;

    public /* synthetic */ eza(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.S1();
                break;
            case 1:
                pyc.O0(d2bVar.a, d2bVar.H0, d2bVar.getContext());
                break;
            default:
                d2bVar.S1();
                break;
        }
    }
}
