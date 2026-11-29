// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg8 b;

    public /* synthetic */ ig8(kg8 kg8Var, byte b) {
        this.a = b;
        this.b = kg8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kg8 kg8Var = this.b;
        switch (b) {
            case 0:
                kg8Var.d.a(false);
                break;
            default:
                Runnable runnable = kg8Var.I;
                kg8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = kg8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
