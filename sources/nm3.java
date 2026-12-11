// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm3 b;

    public /* synthetic */ nm3(sm3 sm3Var, byte b) {
        this.a = b;
        this.b = sm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sm3 sm3Var = this.b;
        switch (b) {
            case 0:
                sm3Var.X(false);
                break;
            default:
                sm3Var.O(true);
                break;
        }
    }
}
