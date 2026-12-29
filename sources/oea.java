// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xea b;

    public /* synthetic */ oea(xea xeaVar, byte b) {
        this.a = b;
        this.b = xeaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xea xeaVar = this.b;
        switch (b) {
            case 0:
                xeaVar.W0(false);
                break;
            case 1:
                xeaVar.W0(true);
                break;
            case 2:
                v4b v4bVar = new v4b(xeaVar.getContext(), xeaVar.S1, xeaVar.T1, xeaVar.K0, null);
                long j = xeaVar.W1.id;
                String str = xeaVar.Z1;
                v4bVar.r3 = true;
                h7b.v(v4bVar.a, false).H(j, new yn9(v4bVar, str, (byte) 14));
                break;
            case 3:
                e10.X0(xeaVar.K0, xeaVar.getContext(), xeaVar.W1);
                break;
            case 4:
                new b9b(xeaVar.getContext(), xeaVar.K0).show();
                break;
            default:
                xeaVar.dismiss();
                break;
        }
    }
}
