// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class js7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs7 b;
    public final /* synthetic */ at7 c;

    public /* synthetic */ js7(zs7 zs7Var, at7 at7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
        this.c = at7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        at7 at7Var = this.c;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.y0(at7Var.g);
                break;
            case 1:
                zs7Var.y0(at7Var.h);
                break;
            case 2:
                zs7Var.y0(at7Var.d);
                break;
            default:
                zs7Var.getClass();
                if (!at7Var.j) {
                    at7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        us7 us7Var = zs7Var.b[i].g;
                        if (us7Var != null) {
                            us7Var.h3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
