// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd8 b;
    public final /* synthetic */ r7a c;

    public /* synthetic */ cd8(xd8 xd8Var, r7a r7aVar, byte b) {
        this.a = b;
        this.b = xd8Var;
        this.c = r7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r7a r7aVar = this.c;
        xd8 xd8Var = this.b;
        switch (b) {
            case 0:
                xd8Var.x0(r7aVar, true);
                break;
            default:
                xd8Var.v0(r7aVar);
                break;
        }
    }
}
