// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu9 b;

    public /* synthetic */ ou9(tu9 tu9Var, byte b) {
        this.a = b;
        this.b = tu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tu9 tu9Var = this.b;
        switch (b) {
            case 0:
                tu9Var.U0();
                break;
            default:
                tu9Var.g2.O(true);
                an.i3(new ou9(tu9Var, (byte) 0), 150L);
                break;
        }
    }
}
