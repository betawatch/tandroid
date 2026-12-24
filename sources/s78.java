// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v78 b;

    public /* synthetic */ s78(v78 v78Var, byte b) {
        this.a = b;
        this.b = v78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                v78Var.c = null;
                hm8 hm8Var = v78Var.a;
                if (hm8Var != null) {
                    hm8Var.A2();
                    break;
                }
                break;
            default:
                v78Var.b();
                break;
        }
    }
}
