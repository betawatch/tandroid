// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ fp7 c;

    public /* synthetic */ qo7(ep7 ep7Var, fp7 fp7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = fp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fp7 fp7Var = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.l0(fp7Var.g);
                break;
            case 1:
                ep7Var.l0(fp7Var.h);
                break;
            case 2:
                ep7Var.l0(fp7Var.d);
                break;
            default:
                ep7Var.getClass();
                if (!fp7Var.j) {
                    fp7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        ap7 ap7Var = ep7Var.b[i].f;
                        if (ap7Var != null) {
                            ap7Var.g3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
