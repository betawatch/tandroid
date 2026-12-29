// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu7 b;
    public final /* synthetic */ yu7 c;

    public /* synthetic */ gu7(xu7 xu7Var, yu7 yu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
        this.c = yu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yu7 yu7Var = this.c;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.F0(yu7Var.g);
                break;
            case 1:
                xu7Var.F0(yu7Var.h);
                break;
            case 2:
                xu7Var.F0(yu7Var.d);
                break;
            default:
                xu7Var.getClass();
                if (!yu7Var.j) {
                    yu7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        su7 su7Var = xu7Var.b[i].h;
                        if (su7Var != null) {
                            su7Var.j3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
