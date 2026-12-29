// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class gf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ k2d c;

    public /* synthetic */ gf7(mk7 mk7Var, k2d k2dVar, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = k2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k2d k2dVar = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                mk7Var.m1.remove(Long.valueOf(k2dVar.id));
                break;
            case 1:
                mk7Var.i3(k2dVar, mk7Var.p1, true, null);
                break;
            default:
                mk7Var.getContactsController().a(k2dVar);
                break;
        }
    }
}
