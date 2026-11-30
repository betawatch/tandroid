// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq8 b;

    public /* synthetic */ eq8(jq8 jq8Var, byte b) {
        this.a = b;
        this.b = jq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jq8 jq8Var = this.b;
        switch (b) {
            case 0:
                nk2 nk2Var = jq8Var.h;
                if (nk2Var != null) {
                    nk2Var.close();
                    break;
                }
                break;
            default:
                jq8Var.a();
                break;
        }
    }
}
