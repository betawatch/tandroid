// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class io1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv5 b;

    public /* synthetic */ io1(uv5 uv5Var, byte b) {
        this.a = b;
        this.b = uv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv5 uv5Var = this.b;
        switch (b) {
            case 0:
                uv5Var.s();
                break;
            case 1:
                uv5Var.s();
                break;
            case 2:
                uv5Var.I0 = false;
                Runnable runnable = uv5Var.p;
                if (runnable != null) {
                    uv5Var.p = null;
                    runnable.run();
                    break;
                }
                break;
            case 3:
                uv5Var.s();
                break;
            case 4:
                nv5 nv5Var = uv5Var.m;
                if (nv5Var != null) {
                    pm.x1(nv5Var.getContentView());
                    break;
                }
                break;
            case 5:
                nv5 nv5Var2 = uv5Var.m;
                if (nv5Var2 != null) {
                    pm.x1(nv5Var2.getContentView());
                    break;
                }
                break;
            case 6:
                nv5 nv5Var3 = uv5Var.m;
                if (nv5Var3 != null) {
                    pm.x1(nv5Var3.getContentView());
                    break;
                }
                break;
            case 7:
                uv5Var.s();
                break;
            case 8:
                uv5Var.s();
                break;
            default:
                uv5Var.v();
                break;
        }
    }
}
