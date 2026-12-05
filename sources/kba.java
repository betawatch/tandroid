// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tba b;

    public /* synthetic */ kba(tba tbaVar, byte b) {
        this.a = b;
        this.b = tbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tba tbaVar = this.b;
        switch (b) {
            case 0:
                tbaVar.V0(false);
                break;
            case 1:
                tbaVar.V0(true);
                break;
            case 2:
                d2b d2bVar = new d2b(tbaVar.getContext(), tbaVar.P1, tbaVar.Q1, tbaVar.H0, null);
                long j = tbaVar.T1.id;
                String str = tbaVar.W1;
                d2bVar.h3 = true;
                o4b.v(d2bVar.a, false).H(j, new xx9(d2bVar, str, (byte) 9));
                break;
            case 3:
                e00.W0(tbaVar.H0, tbaVar.getContext(), tbaVar.T1);
                break;
            case 4:
                new i6b(tbaVar.getContext(), tbaVar.H0).show();
                break;
            default:
                tbaVar.dismiss();
                break;
        }
    }
}
