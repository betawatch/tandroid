// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ rs7(st7 st7Var, int i, byte b) {
        this.a = b;
        this.b = st7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nt7 nt7Var;
        byte b = this.a;
        int i = this.c;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                st7Var.e2(i);
                break;
            case 1:
                if (!st7Var.h && (nt7Var = st7Var.b[i].h) != null) {
                    nt7Var.post(new rs7(st7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                st7Var.H1(i);
                break;
            case 3:
                st7Var.J1(i);
                st7Var.H1(i);
                st7Var.e2(i);
                break;
            default:
                st7Var.J1(i);
                st7Var.H1(i);
                st7Var.m2();
                st7Var.j2(i, false);
                break;
        }
    }
}
