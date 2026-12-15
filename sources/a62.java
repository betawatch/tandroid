// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i62 b;
    public final /* synthetic */ jq5 c;

    public /* synthetic */ a62(i62 i62Var, jq5 jq5Var, byte b) {
        this.a = b;
        this.b = i62Var;
        this.c = jq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jq5 jq5Var = this.c;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((mo2) jq5Var).x();
                } catch (Exception unused) {
                }
                bm.f3(new a62(i62Var, jq5Var, (byte) 1));
                break;
            default:
                i62Var.j0(jq5Var);
                break;
        }
    }
}
