// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p26 b;
    public final /* synthetic */ fi8 c;

    public /* synthetic */ n26(p26 p26Var, fi8 fi8Var, byte b) {
        this.a = b;
        this.b = p26Var;
        this.c = fi8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fi8 fi8Var = this.c;
        p26 p26Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new n26(p26Var, fi8Var, (byte) 1));
                break;
            default:
                p26Var.i = fi8Var.a;
                break;
        }
    }
}
