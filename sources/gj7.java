// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj7 b;

    public /* synthetic */ gj7(vj7 vj7Var, byte b) {
        this.a = b;
        this.b = vj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        vj7 vj7Var = this.b;
        switch (b) {
            case 0:
                vj7Var.l();
                break;
            case 1:
                vj7Var.getClass();
                q8b.f(false);
                q8b q8bVar = vj7Var.l0;
                if (q8bVar != null) {
                    q8bVar.b(vj7Var.I);
                }
                an.h3(new gj7(vj7Var, b2));
                break;
            case 2:
                q8b.f(false);
                q8b q8bVar2 = vj7Var.l0;
                if (q8bVar2 != null) {
                    q8bVar2.b(vj7Var.I);
                }
                an.h3(new gj7(vj7Var, (byte) 3));
                break;
            default:
                vj7Var.k();
                break;
        }
    }
}
