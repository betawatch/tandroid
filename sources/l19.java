// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z19 b;
    public final /* synthetic */ int c;

    public /* synthetic */ l19(z19 z19Var, int i, byte b) {
        this.a = b;
        this.b = z19Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        z19 z19Var = this.b;
        switch (b) {
            case 0:
                z19Var.f.scrollBy(0, i);
                break;
            default:
                ya yaVar = z19Var.f;
                if (yaVar != null) {
                    yaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
