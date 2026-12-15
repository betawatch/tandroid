// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vda b;

    public /* synthetic */ mda(vda vdaVar, byte b) {
        this.a = b;
        this.b = vdaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vda vdaVar = this.b;
        switch (b) {
            case 0:
                vdaVar.V0(false);
                break;
            case 1:
                vdaVar.V0(true);
                break;
            case 2:
                p4b p4bVar = new p4b(vdaVar.getContext(), vdaVar.P1, vdaVar.Q1, vdaVar.H0, null);
                long j = vdaVar.T1.id;
                String str = vdaVar.W1;
                p4bVar.l3 = true;
                a7b.v(p4bVar.a, false).H(j, new qo9(p4bVar, str, (byte) 12));
                break;
            case 3:
                p00.W0(vdaVar.H0, vdaVar.getContext(), vdaVar.T1);
                break;
            case 4:
                new w8b(vdaVar.getContext(), vdaVar.H0).show();
                break;
            default:
                vdaVar.dismiss();
                break;
        }
    }
}
