// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns8 b;

    public /* synthetic */ fs8(ns8 ns8Var, boolean z) {
        this.a = (byte) 0;
        this.b = ns8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ns8 ns8Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new fs8(ns8Var, (byte) 3));
                pd2 pd2Var = ns8Var.P;
                if (pd2Var != null) {
                    pd2Var.setVisibility(0);
                    pd2 pd2Var2 = ns8Var.P;
                    pd2Var2.j6 = null;
                    pd2Var2.invalidate();
                }
                vu1 vu1Var = ns8Var.i0;
                if (vu1Var != null) {
                    nm.h3(vu1Var);
                    ns8Var.i0 = null;
                    break;
                }
                break;
            case 1:
                ns8Var.b(false);
                break;
            case 2:
                ns8Var.b(false);
                break;
            default:
                ns8Var.c();
                break;
        }
    }

    public /* synthetic */ fs8(ns8 ns8Var, byte b) {
        this.a = b;
        this.b = ns8Var;
    }
}
