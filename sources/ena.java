// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ena implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nna b;

    public /* synthetic */ ena(nna nnaVar, byte b) {
        this.a = b;
        this.b = nnaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nna nnaVar = this.b;
        switch (b) {
            case 0:
                nnaVar.W0(false);
                break;
            case 1:
                nnaVar.W0(true);
                break;
            case 2:
                meb mebVar = new meb(nnaVar.getContext(), nnaVar.S1, nnaVar.T1, nnaVar.K0, null);
                long j = nnaVar.W1.id;
                String str = nnaVar.Z1;
                mebVar.r3 = true;
                ygb.v(mebVar.a, false).H(j, new vh9(mebVar, str, (byte) 16));
                break;
            case 3:
                v10.X0(nnaVar.K0, nnaVar.getContext(), nnaVar.W1);
                break;
            case 4:
                new tib(nnaVar.getContext(), nnaVar.K0).show();
                break;
            default:
                nnaVar.dismiss();
                break;
        }
    }
}
