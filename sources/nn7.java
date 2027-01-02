// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo7 b;
    public final /* synthetic */ fo7 c;

    public /* synthetic */ nn7(eo7 eo7Var, fo7 fo7Var, byte b) {
        this.a = b;
        this.b = eo7Var;
        this.c = fo7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fo7 fo7Var = this.c;
        eo7 eo7Var = this.b;
        switch (b) {
            case 0:
                eo7Var.F0(fo7Var.g);
                break;
            case 1:
                eo7Var.F0(fo7Var.h);
                break;
            case 2:
                eo7Var.F0(fo7Var.d);
                break;
            default:
                eo7Var.getClass();
                if (!fo7Var.j) {
                    fo7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        zn7 zn7Var = eo7Var.b[i].h;
                        if (zn7Var != null) {
                            zn7Var.j3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
