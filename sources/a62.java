// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i62 b;
    public final /* synthetic */ jp5 c;

    public /* synthetic */ a62(i62 i62Var, jp5 jp5Var, byte b) {
        this.a = b;
        this.b = i62Var;
        this.c = jp5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jp5 jp5Var = this.c;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((ao2) jp5Var).y();
                } catch (Exception unused) {
                }
                am.f3(new a62(i62Var, jp5Var, (byte) 1));
                break;
            default:
                i62Var.i0(jp5Var);
                break;
        }
    }
}
