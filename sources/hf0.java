// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class hf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ay4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hf0(ay4 ay4Var, Object obj, byte b) {
        this.a = b;
        this.b = ay4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        ay4 ay4Var = this.b;
        switch (b) {
            case 0:
                if (ay4Var.a == 0) {
                    ay4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = ay4Var.a - 1;
                ay4Var.a = i;
                if (i == 0) {
                    ay4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
