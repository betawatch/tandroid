// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class as1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ yx1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ as1(int i, yx1 yx1Var, boolean z) {
        this.b = i;
        this.c = yx1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        yx1 yx1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                yx1Var.ud(b2, z);
                break;
            default:
                if (b2 != 2) {
                    yx1Var.qa();
                    yx1Var.Pc();
                }
                zt2.f(d61.b0(yx1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ as1(yx1 yx1Var, boolean z, int i) {
        this.c = yx1Var;
        this.d = z;
        this.b = i;
    }
}
