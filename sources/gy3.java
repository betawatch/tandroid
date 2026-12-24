// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class gy3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy3 b;
    public final /* synthetic */ jy3 c;

    public /* synthetic */ gy3(iy3 iy3Var, jy3 jy3Var, byte b) {
        this.a = b;
        this.b = iy3Var;
        this.c = jy3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jy3 jy3Var = this.c;
        iy3 iy3Var = this.b;
        switch (b) {
            case 0:
                jy3Var.J(iy3Var.a, iy3Var.b);
                break;
            default:
                jy3Var.z(iy3Var.a, iy3Var.b);
                break;
        }
    }
}
