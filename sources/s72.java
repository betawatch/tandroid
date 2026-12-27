// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a82 b;
    public final /* synthetic */ zv5 c;

    public /* synthetic */ s72(a82 a82Var, zv5 zv5Var, byte b) {
        this.a = b;
        this.b = a82Var;
        this.c = zv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zv5 zv5Var = this.c;
        a82 a82Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((jq2) zv5Var).t();
                } catch (Exception unused) {
                }
                an.h3(new s72(a82Var, zv5Var, (byte) 1));
                break;
            default:
                a82Var.j0(zv5Var);
                break;
        }
    }
}
