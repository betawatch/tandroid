// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st7 b;
    public final /* synthetic */ tt7 c;

    public /* synthetic */ bt7(st7 st7Var, tt7 tt7Var, byte b) {
        this.a = b;
        this.b = st7Var;
        this.c = tt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tt7 tt7Var = this.c;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                st7Var.F0(tt7Var.g);
                break;
            case 1:
                st7Var.F0(tt7Var.h);
                break;
            case 2:
                st7Var.F0(tt7Var.d);
                break;
            default:
                st7Var.getClass();
                if (!tt7Var.j) {
                    tt7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        nt7 nt7Var = st7Var.b[i].h;
                        if (nt7Var != null) {
                            nt7Var.j3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
