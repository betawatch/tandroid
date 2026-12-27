// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq3 b;

    public /* synthetic */ cq3(jq3 jq3Var, byte b) {
        this.a = b;
        this.b = jq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jq3 jq3Var = this.b;
        switch (b) {
            case 0:
                for (xp3 xp3Var : jq3Var.V.i0) {
                    ((vh6) xp3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                jq3Var.K();
                break;
        }
    }
}
