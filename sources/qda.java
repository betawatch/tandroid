// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zda b;

    public /* synthetic */ qda(zda zdaVar, byte b) {
        this.a = b;
        this.b = zdaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zda zdaVar = this.b;
        switch (b) {
            case 0:
                zdaVar.V0(false);
                break;
            case 1:
                zdaVar.V0(true);
                break;
            case 2:
                t4b t4bVar = new t4b(zdaVar.getContext(), zdaVar.P1, zdaVar.Q1, zdaVar.H0, null);
                long j = zdaVar.T1.id;
                String str = zdaVar.W1;
                t4bVar.l3 = true;
                e7b.v(t4bVar.a, false).H(j, new uo9(t4bVar, str, (byte) 12));
                break;
            case 3:
                p00.W0(zdaVar.H0, zdaVar.getContext(), zdaVar.T1);
                break;
            case 4:
                new a9b(zdaVar.getContext(), zdaVar.H0).show();
                break;
            default:
                zdaVar.dismiss();
                break;
        }
    }
}
