// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt7 b;
    public final /* synthetic */ kt7 c;

    public /* synthetic */ ts7(jt7 jt7Var, kt7 kt7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
        this.c = kt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kt7 kt7Var = this.c;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                jt7Var.z0(kt7Var.g);
                break;
            case 1:
                jt7Var.z0(kt7Var.h);
                break;
            case 2:
                jt7Var.z0(kt7Var.d);
                break;
            default:
                jt7Var.getClass();
                if (!kt7Var.j) {
                    kt7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        et7 et7Var = jt7Var.b[i].g;
                        if (et7Var != null) {
                            et7Var.h3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
