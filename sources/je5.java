// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class je5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ke5 b;

    public /* synthetic */ je5(ke5 ke5Var, byte b) {
        this.a = b;
        this.b = ke5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ke5 ke5Var = this.b;
        switch (b) {
            case 0:
                vb vbVar = ke5Var.b;
                if (vbVar != null) {
                    vbVar.setVisibility(0);
                }
                am.g3(new je5(ke5Var, (byte) 2), 16L);
                break;
            case 1:
                vb vbVar2 = ke5Var.b;
                if (vbVar2 != null) {
                    vbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                ke5Var.b();
                break;
        }
    }
}
