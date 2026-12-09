// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l62 b;
    public final /* synthetic */ kp5 c;

    public /* synthetic */ d62(l62 l62Var, kp5 kp5Var, byte b) {
        this.a = b;
        this.b = l62Var;
        this.c = kp5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kp5 kp5Var = this.c;
        l62 l62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((ao2) kp5Var).y();
                } catch (Exception unused) {
                }
                bm.f3(new d62(l62Var, kp5Var, (byte) 1));
                break;
            default:
                l62Var.i0(kp5Var);
                break;
        }
    }
}
