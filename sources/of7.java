// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class of7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ bxb c;

    public /* synthetic */ of7(mk7 mk7Var, bxb bxbVar, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = bxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bxb bxbVar = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                mk7Var.g(bxbVar);
                break;
            case 1:
                mk7Var.getNotificationCenter().k(93, bxbVar);
                break;
            case 2:
                mk7Var.E(bxbVar.id, true);
                break;
            case 3:
                mk7Var.getNotificationCenter().k(93, bxbVar);
                break;
            case 4:
                mk7Var.getNotificationCenter().k(ex7.A5, Long.valueOf(bxbVar.id), Boolean.valueOf(bxbVar.forum), Boolean.valueOf(bxbVar.forum_tabs), Boolean.valueOf(bxbVar.forum_sidebar));
                break;
            default:
                mk7Var.m5(null);
                mk7Var.getNotificationCenter().k(ex7.c6, Long.valueOf(bxbVar.id), Boolean.valueOf(bxbVar.collapsed_in_dialogs));
                mk7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }
}
