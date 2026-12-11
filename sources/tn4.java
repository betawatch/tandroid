// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class tn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn4 b;
    public final /* synthetic */ ox9 c;

    public /* synthetic */ tn4(yn4 yn4Var, ox9 ox9Var, byte b) {
        this.a = b;
        this.b = yn4Var;
        this.c = ox9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ox9 ox9Var = this.c;
        yn4 yn4Var = this.b;
        yn4Var.getClass();
        switch (b) {
            case 0:
                am.g3(new tn4(yn4Var, ox9Var, (byte) 1), 320L);
                break;
            default:
                ox9Var.a(new fm3(yn4Var, (byte) 9));
                break;
        }
    }
}
