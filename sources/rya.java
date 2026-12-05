// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;
    public final /* synthetic */ long c;

    public /* synthetic */ rya(d2b d2bVar, long j, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.T1(j);
                break;
            case 1:
                d2bVar.T1(j);
                break;
            case 2:
                pya pyaVar = d2bVar.o3;
                d2bVar.u2(1, true, null);
                if (j > 0) {
                    pl.r(pyaVar);
                    pl.e3(pyaVar);
                    break;
                }
                break;
            case 3:
                d2bVar.T1(j);
                break;
            case 4:
                d2bVar.T1(j);
                break;
            case 5:
                h6b h6bVar = new h6b(d2bVar.getContext(), d2bVar.H0, this.c, 10, null, new pza((Object) d2bVar, (Object) new boolean[]{false}, (byte) 4), 0L);
                h6bVar.setOnDismissListener(new yza(d2bVar, (byte) 0));
                h6bVar.show();
                break;
            case 6:
                d2bVar.P1(j);
                break;
            case 7:
                d2bVar.T1(j);
                break;
            case 8:
                d2bVar.P1(j);
                break;
            case 9:
                d2bVar.T1(j);
                break;
            case 10:
                d2bVar.P1(j);
                break;
            case 11:
                d2bVar.T1(j);
                break;
            default:
                d2bVar.P1(j);
                break;
        }
    }
}
