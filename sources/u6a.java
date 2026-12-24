// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp8 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ u6a(zp8 zp8Var, Exception exc, byte b) {
        this.a = b;
        this.b = zp8Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        zp8 zp8Var = this.b;
        switch (b) {
            case 0:
                ((f7a) zp8Var.b).k(exc);
                break;
            default:
                f7a f7aVar = (f7a) zp8Var.b;
                f7aVar.o.a("recording segment interrupted in state=".concat(dg9.B(f7aVar.k0)), exc);
                int i = f7aVar.k0;
                if (i != 3) {
                    if (i == 2) {
                        f7aVar.I = true;
                        break;
                    }
                } else {
                    f7aVar.w();
                    break;
                }
                break;
        }
    }
}
