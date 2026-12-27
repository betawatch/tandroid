// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ez5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ ez5(gz5 gz5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = gz5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        gz5 gz5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                gz5Var.h.u.remove(gz5Var.a.e);
                an.h3(new ez5(gz5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                zy5 zy5Var = gz5Var.a;
                if (!booleanValue) {
                    q28.f(zy5Var.o).k(q28.b2, zy5Var.e, 2);
                    break;
                } else {
                    q28.f(zy5Var.o).k(q28.a2, zy5Var.e, zy5Var.p);
                    break;
                }
        }
    }
}
