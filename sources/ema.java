// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ema implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nma b;

    public /* synthetic */ ema(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nma nmaVar = this.b;
        switch (b) {
            case 0:
                nmaVar.W0(false);
                break;
            case 1:
                nmaVar.W0(true);
                break;
            case 2:
                ndb ndbVar = new ndb(nmaVar.getContext(), nmaVar.S1, nmaVar.T1, nmaVar.K0, null);
                long j = nmaVar.W1.id;
                String str = nmaVar.Z1;
                ndbVar.r3 = true;
                zfb.v(ndbVar.a, false).H(j, new ut9(ndbVar, str, (byte) 15));
                break;
            case 3:
                v10.X0(nmaVar.K0, nmaVar.getContext(), nmaVar.W1);
                break;
            case 4:
                new uhb(nmaVar.getContext(), nmaVar.K0).show();
                break;
            default:
                nmaVar.dismiss();
                break;
        }
    }
}
