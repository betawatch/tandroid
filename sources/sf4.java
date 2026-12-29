// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class sf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ sf4(ag4 ag4Var, int i, byte b) {
        this.a = b;
        this.b = ag4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ag4 ag4Var = this.b;
        switch (b) {
            case 0:
                ng4 ng4Var = ag4Var.f0;
                if (ng4Var != null) {
                    ng4Var.b(ag4Var, i);
                }
                ag4Var.i();
                break;
            case 1:
                ag4Var.C0.add(Integer.valueOf(i));
                break;
            case 2:
                ag4Var.C0.remove(Integer.valueOf(i));
                break;
            default:
                ag4Var.C0.remove(Integer.valueOf(i));
                break;
        }
    }
}
