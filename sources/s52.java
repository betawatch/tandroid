// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a62 b;
    public final /* synthetic */ kq5 c;

    public /* synthetic */ s52(a62 a62Var, kq5 kq5Var, byte b) {
        this.a = b;
        this.b = a62Var;
        this.c = kq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kq5 kq5Var = this.c;
        a62 a62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((un2) kq5Var).z();
                } catch (Exception unused) {
                }
                nm.h3(new s52(a62Var, kq5Var, (byte) 1));
                break;
            default:
                a62Var.j0(kq5Var);
                break;
        }
    }
}
