// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ dn7(eo7 eo7Var, int i, byte b) {
        this.a = b;
        this.b = eo7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn7 zn7Var;
        byte b = this.a;
        int i = this.c;
        eo7 eo7Var = this.b;
        switch (b) {
            case 0:
                eo7Var.e2(i);
                break;
            case 1:
                if (!eo7Var.h && (zn7Var = eo7Var.b[i].h) != null) {
                    zn7Var.post(new dn7(eo7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                eo7Var.H1(i);
                break;
            case 3:
                eo7Var.J1(i);
                eo7Var.H1(i);
                eo7Var.e2(i);
                break;
            default:
                eo7Var.J1(i);
                eo7Var.H1(i);
                eo7Var.m2();
                eo7Var.j2(i, false);
                break;
        }
    }
}
