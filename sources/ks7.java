// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ks7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ks7(mt7 mt7Var, int i, byte b) {
        this.a = b;
        this.b = mt7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ht7 ht7Var;
        byte b = this.a;
        int i = this.c;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.X1(i);
                break;
            case 1:
                if (!mt7Var.h && (ht7Var = mt7Var.b[i].g) != null) {
                    ht7Var.post(new ks7(mt7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                mt7Var.C1(i);
                break;
            case 3:
                mt7Var.E1(i);
                mt7Var.C1(i);
                mt7Var.X1(i);
                break;
            default:
                mt7Var.E1(i);
                mt7Var.C1(i);
                mt7Var.f2();
                mt7Var.c2(i, false);
                break;
        }
    }
}
