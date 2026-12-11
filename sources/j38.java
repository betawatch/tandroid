// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class j38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fjb b;

    public /* synthetic */ j38(fjb fjbVar, byte b) {
        this.a = b;
        this.b = fjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fjb fjbVar = this.b;
        switch (b) {
            case 0:
                a48 a48Var = fjbVar.O1;
                if (a48Var != null) {
                    a48Var.D0();
                    break;
                }
                break;
            default:
                fjbVar.e2.q1.setVisibility(8);
                break;
        }
    }
}
