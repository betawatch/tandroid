// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu9 b;

    public /* synthetic */ uu9(yu9 yu9Var, byte b) {
        this.a = b;
        this.b = yu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yu9 yu9Var = this.b;
        switch (b) {
            case 0:
                yu9Var.U0();
                break;
            default:
                yu9Var.g2.O(true);
                cn.h3(new uu9(yu9Var, (byte) 0), 150L);
                break;
        }
    }
}
