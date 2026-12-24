// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class it4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt4 b;
    public final /* synthetic */ fz9 c;

    public /* synthetic */ it4(nt4 nt4Var, fz9 fz9Var, byte b) {
        this.a = b;
        this.b = nt4Var;
        this.c = fz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fz9 fz9Var = this.c;
        nt4 nt4Var = this.b;
        nt4Var.getClass();
        switch (b) {
            case 0:
                cn.h3(new it4(nt4Var, fz9Var, (byte) 1), 320L);
                break;
            default:
                fz9Var.a(new lq3(nt4Var, (byte) 9));
                break;
        }
    }
}
