// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ica implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rca b;

    public /* synthetic */ ica(rca rcaVar, byte b) {
        this.a = b;
        this.b = rcaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rca rcaVar = this.b;
        switch (b) {
            case 0:
                rcaVar.V0(false);
                break;
            case 1:
                rcaVar.V0(true);
                break;
            case 2:
                d3b d3bVar = new d3b(rcaVar.getContext(), rcaVar.P1, rcaVar.Q1, rcaVar.H0, null);
                long j = rcaVar.T1.id;
                String str = rcaVar.W1;
                d3bVar.l3 = true;
                o5b.v(d3bVar.a, false).H(j, new yn9(d3bVar, str, (byte) 11));
                break;
            case 3:
                o00.W0(rcaVar.H0, rcaVar.getContext(), rcaVar.T1);
                break;
            case 4:
                new j7b(rcaVar.getContext(), rcaVar.H0).show();
                break;
            default:
                rcaVar.dismiss();
                break;
        }
    }
}
