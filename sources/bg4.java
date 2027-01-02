// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf4 b;

    public /* synthetic */ bg4(vf4 vf4Var, byte b) {
        this.a = b;
        this.b = vf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vf4 vf4Var = this.b;
        switch (b) {
            case 0:
                vf4Var.b();
                break;
            case 1:
                vf4Var.a();
                break;
            default:
                hvb hvbVar = vf4Var.H;
                switch (vf4Var.I) {
                    case 0:
                        wf4 wf4Var = (wf4) ((d83) vf4Var.J).e;
                        wf4Var.T1.remove(hvbVar);
                        wf4Var.X0();
                        wf4Var.Y0(true);
                        break;
                    default:
                        ((fg4) ((z71) vf4Var.J).f).z0(hvbVar);
                        break;
                }
        }
    }
}
