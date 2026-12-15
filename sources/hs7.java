// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ hs7(jt7 jt7Var, int i, byte b) {
        this.a = b;
        this.b = jt7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        et7 et7Var;
        byte b = this.a;
        int i = this.c;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                jt7Var.X1(i);
                break;
            case 1:
                if (!jt7Var.h && (et7Var = jt7Var.b[i].g) != null) {
                    et7Var.post(new hs7(jt7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                jt7Var.C1(i);
                break;
            case 3:
                jt7Var.E1(i);
                jt7Var.C1(i);
                jt7Var.X1(i);
                break;
            default:
                jt7Var.E1(i);
                jt7Var.C1(i);
                jt7Var.f2();
                jt7Var.c2(i, false);
                break;
        }
    }
}
