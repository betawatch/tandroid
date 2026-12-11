// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class im6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ im6(qm6 qm6Var, int i, byte b) {
        this.a = b;
        this.b = qm6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qm6 qm6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new im6(qm6Var, i, (byte) 1));
                break;
            case 1:
                qm6Var.z(i);
                break;
            default:
                qm6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
