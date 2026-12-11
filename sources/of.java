// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class of implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk7 b;

    public /* synthetic */ of(qk7 qk7Var, byte b) {
        this.a = b;
        this.b = qk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qk7 qk7Var = this.b;
        switch (b) {
            case 0:
                qk7Var.f(false);
                break;
            case 1:
                qk7Var.f(false);
                break;
            default:
                qk7Var.f(true);
                break;
        }
    }
}
