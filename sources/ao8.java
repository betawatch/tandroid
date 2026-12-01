// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do8 b;

    public /* synthetic */ ao8(do8 do8Var, byte b) {
        this.a = b;
        this.b = do8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        do8 do8Var = this.b;
        switch (b) {
            case 0:
                do8Var.a(true);
                break;
            default:
                do8Var.d();
                break;
        }
    }
}
