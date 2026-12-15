// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yda b;

    public /* synthetic */ pda(yda ydaVar, byte b) {
        this.a = b;
        this.b = ydaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yda ydaVar = this.b;
        switch (b) {
            case 0:
                ydaVar.V0(false);
                break;
            case 1:
                ydaVar.V0(true);
                break;
            case 2:
                s4b s4bVar = new s4b(ydaVar.getContext(), ydaVar.P1, ydaVar.Q1, ydaVar.H0, null);
                long j = ydaVar.T1.id;
                String str = ydaVar.W1;
                s4bVar.l3 = true;
                d7b.v(s4bVar.a, false).H(j, new to9(s4bVar, str, (byte) 12));
                break;
            case 3:
                p00.W0(ydaVar.H0, ydaVar.getContext(), ydaVar.T1);
                break;
            case 4:
                new z8b(ydaVar.getContext(), ydaVar.H0).show();
                break;
            default:
                ydaVar.dismiss();
                break;
        }
    }
}
