// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si4 b;

    public /* synthetic */ pi4(si4 si4Var, byte b) {
        this.a = b;
        this.b = si4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        si4 si4Var = this.b;
        switch (b) {
            case 0:
                si4Var.d();
                break;
            case 1:
                si4Var.a();
                break;
            default:
                si4Var.b(si4Var.E);
                break;
        }
    }
}
