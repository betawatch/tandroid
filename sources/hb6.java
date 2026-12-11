// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob6 b;

    public /* synthetic */ hb6(ob6 ob6Var, byte b) {
        this.a = b;
        this.b = ob6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ob6 ob6Var = this.b;
        switch (b) {
            case 0:
                v11.u(ob6Var.getParentActivity(), jh6.M0(2131745812, null));
                break;
            case 1:
                ob6Var.r.d.requestFocus();
                am.H3(ob6Var.r.d);
                break;
            default:
                ob6Var.r.d.clearFocus();
                am.w1(ob6Var.r.d);
                break;
        }
    }
}
