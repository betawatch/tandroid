// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o00 b;

    public /* synthetic */ e00(o00 o00Var, byte b) {
        this.a = b;
        this.b = o00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o00 o00Var = this.b;
        switch (b) {
            case 0:
                o00Var.onBackPressed();
                break;
            default:
                o00Var.V0();
                break;
        }
    }
}
