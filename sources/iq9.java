// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq9 b;

    public /* synthetic */ iq9(jq9 jq9Var, byte b) {
        this.a = b;
        this.b = jq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                lq9 lq9Var = jq9Var.b.d;
                if (lq9Var != null) {
                    lq9Var.postRunnable(lq9Var.x);
                    break;
                }
                break;
            case 1:
                lq9 lq9Var2 = jq9Var.b.d;
                if (lq9Var2 != null) {
                    lq9Var2.postRunnable(lq9Var2.x);
                    break;
                }
                break;
            default:
                nq9 nq9Var = jq9Var.b;
                lq9 lq9Var3 = nq9Var.d;
                lq9Var3.getClass();
                lq9Var3.postRunnable(new kq9(lq9Var3, (byte) 1));
                nq9Var.d = null;
                break;
        }
    }
}
