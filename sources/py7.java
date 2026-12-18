// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class py7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ py7(pz7 pz7Var, int i, byte b) {
        this.a = b;
        this.b = pz7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kz7 kz7Var;
        byte b = this.a;
        int i = this.c;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.e2(i);
                break;
            case 1:
                if (!pz7Var.h && (kz7Var = pz7Var.b[i].g) != null) {
                    kz7Var.post(new py7(pz7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                pz7Var.J1(i);
                break;
            case 3:
                pz7Var.L1(i);
                pz7Var.J1(i);
                pz7Var.e2(i);
                break;
            default:
                pz7Var.L1(i);
                pz7Var.J1(i);
                pz7Var.m2();
                pz7Var.j2(i, false);
                break;
        }
    }
}
