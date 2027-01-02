// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class db9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb9 b;

    public /* synthetic */ db9(jb9 jb9Var, byte b) {
        this.a = b;
        this.b = jb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jb9 jb9Var = this.b;
        switch (b) {
            case 0:
                ib9 ib9Var = jb9Var.a;
                if (ib9Var != null) {
                    ib9Var.N();
                    break;
                }
                break;
            case 1:
                jb9Var.c.a(jb9Var.r);
                hb9 hb9Var = jb9Var.d;
                hb9Var.getClass();
                hb9Var.postRunnable(new gb9(hb9Var, (byte) 1));
                jb9Var.d = null;
                break;
            default:
                jb9Var.c.q(jb9Var.y);
                break;
        }
    }
}
