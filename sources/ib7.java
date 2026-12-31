// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ib7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ iqb c;

    public /* synthetic */ ib7(gg7 gg7Var, iqb iqbVar, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = iqbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iqb iqbVar = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.g(iqbVar);
                break;
            case 1:
                gg7Var.getNotificationCenter().k(93, iqbVar);
                break;
            case 2:
                gg7Var.E(iqbVar.id, true);
                break;
            case 3:
                gg7Var.getNotificationCenter().k(93, iqbVar);
                break;
            case 4:
                gg7Var.getNotificationCenter().k(ws7.A5, Long.valueOf(iqbVar.id), Boolean.valueOf(iqbVar.forum), Boolean.valueOf(iqbVar.forum_tabs), Boolean.valueOf(iqbVar.forum_sidebar));
                break;
            default:
                gg7Var.m5(null);
                gg7Var.getNotificationCenter().k(ws7.c6, Long.valueOf(iqbVar.id), Boolean.valueOf(iqbVar.collapsed_in_dialogs));
                gg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }
}
