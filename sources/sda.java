// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bea b;

    public /* synthetic */ sda(bea beaVar, byte b) {
        this.a = b;
        this.b = beaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bea beaVar = this.b;
        switch (b) {
            case 0:
                beaVar.V0(false);
                break;
            case 1:
                beaVar.V0(true);
                break;
            case 2:
                v4b v4bVar = new v4b(beaVar.getContext(), beaVar.P1, beaVar.Q1, beaVar.H0, null);
                long j = beaVar.T1.id;
                String str = beaVar.W1;
                v4bVar.l3 = true;
                g7b.v(v4bVar.a, false).H(j, new wo9(v4bVar, str, (byte) 12));
                break;
            case 3:
                p00.W0(beaVar.H0, beaVar.getContext(), beaVar.T1);
                break;
            case 4:
                new c9b(beaVar.getContext(), beaVar.H0).show();
                break;
            default:
                beaVar.dismiss();
                break;
        }
    }
}
