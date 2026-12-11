// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class e92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw3 b;

    public /* synthetic */ e92(jw3 jw3Var, byte b) {
        this.a = b;
        this.b = jw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jw3 jw3Var = this.b;
        switch (b) {
            case 0:
                iw3 iw3Var = jw3Var.d;
                iw3Var.requestFocus();
                am.H3(iw3Var);
                break;
            default:
                am.w1(jw3Var.d);
                break;
        }
    }
}
