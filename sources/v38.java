// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;

    public /* synthetic */ v38(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                m48 m48Var = kjbVar.O1;
                if (m48Var != null) {
                    m48Var.D0();
                    break;
                }
                break;
            default:
                kjbVar.e2.q1.setVisibility(8);
                break;
        }
    }
}
