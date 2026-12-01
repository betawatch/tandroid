// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ey8(ty8 ty8Var, int i, byte b) {
        this.a = b;
        this.b = ty8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ty8 ty8Var = this.b;
        switch (b) {
            case 0:
                ty8Var.f.scrollBy(0, i);
                break;
            default:
                va vaVar = ty8Var.f;
                if (vaVar != null) {
                    vaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
