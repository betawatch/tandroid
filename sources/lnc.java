// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class lnc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dkb b;
    public final /* synthetic */ ob3 c;

    public /* synthetic */ lnc(dkb dkbVar, ob3 ob3Var, byte b) {
        this.a = b;
        this.b = dkbVar;
        this.c = ob3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                dkb dkbVar = this.b;
                ob3 ob3Var = this.c;
                mnc mncVar = (mnc) dkbVar.c;
                String str = wjc.a;
                dc3 dc3Var = ((o84) mncVar).a.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 1015, new zb3(U, ob3Var, (byte) 24));
                break;
            default:
                dkb dkbVar2 = this.b;
                ob3 ob3Var2 = this.c;
                synchronized (ob3Var2) {
                }
                mnc mncVar2 = (mnc) dkbVar2.c;
                String str2 = wjc.a;
                t84 t84Var = ((o84) mncVar2).a;
                dc3 dc3Var2 = t84Var.s;
                ck R = dc3Var2.R((d47) dc3Var2.d.e);
                dc3Var2.V(R, 1020, new dv2(R, ob3Var2, (byte) 17));
                t84Var.S = null;
                break;
        }
    }
}
