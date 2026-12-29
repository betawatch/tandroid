// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class l75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i24 b;
    public final /* synthetic */ int c;

    public /* synthetic */ l75(i24 i24Var, int i, byte b) {
        this.a = b;
        this.b = i24Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        i24 i24Var = this.b;
        switch (b) {
            case 0:
                v37 v37Var = ((n75) ((cl2) i24Var.f).d).d;
                if (v37Var != null) {
                    v37Var.j(i);
                    break;
                }
                break;
            default:
                v37 v37Var2 = ((n75) ((cl2) i24Var.f).d).d;
                if (v37Var2 != null) {
                    v37Var2.k(i);
                    break;
                }
                break;
        }
    }
}
