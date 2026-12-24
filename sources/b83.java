// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class b83 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i73 b;
    public final /* synthetic */ w45 c;

    public /* synthetic */ b83(i73 i73Var, w45 w45Var, byte b) {
        this.a = b;
        this.b = i73Var;
        this.c = w45Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        i73 i73Var = this.b;
        switch (b) {
            case 0:
                i73Var.b(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new v45("No provider data returned", (byte) 2);
                }
                i73Var.b(obj);
                break;
            default:
                i73Var.b(obj);
                break;
        }
    }
}
