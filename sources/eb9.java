// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fb9 b;

    public /* synthetic */ eb9(fb9 fb9Var, byte b) {
        this.a = b;
        this.b = fb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fb9 fb9Var = this.b;
        switch (b) {
            case 0:
                hb9 hb9Var = fb9Var.b.d;
                if (hb9Var != null) {
                    hb9Var.postRunnable(hb9Var.x);
                    break;
                }
                break;
            case 1:
                hb9 hb9Var2 = fb9Var.b.d;
                if (hb9Var2 != null) {
                    hb9Var2.postRunnable(hb9Var2.x);
                    break;
                }
                break;
            default:
                jb9 jb9Var = fb9Var.b;
                hb9 hb9Var3 = jb9Var.d;
                hb9Var3.getClass();
                hb9Var3.postRunnable(new gb9(hb9Var3, (byte) 1));
                jb9Var.d = null;
                break;
        }
    }
}
