// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj7 b;

    public /* synthetic */ si7(hj7 hj7Var, byte b) {
        this.a = b;
        this.b = hj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        hj7 hj7Var = this.b;
        switch (b) {
            case 0:
                hj7Var.l();
                break;
            case 1:
                hj7Var.getClass();
                r7b.f(false);
                r7b r7bVar = hj7Var.l0;
                if (r7bVar != null) {
                    r7bVar.b(hj7Var.I);
                }
                an.h3(new si7(hj7Var, b2));
                break;
            case 2:
                r7b.f(false);
                r7b r7bVar2 = hj7Var.l0;
                if (r7bVar2 != null) {
                    r7bVar2.b(hj7Var.I);
                }
                an.h3(new si7(hj7Var, (byte) 3));
                break;
            default:
                hj7Var.k();
                break;
        }
    }
}
