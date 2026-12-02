// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jf9 b;

    public /* synthetic */ df9(jf9 jf9Var, byte b) {
        this.a = b;
        this.b = jf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jf9 jf9Var = this.b;
        switch (b) {
            case 0:
                if9 if9Var = jf9Var.a;
                if (if9Var != null) {
                    if9Var.i();
                    break;
                }
                break;
            case 1:
                jf9Var.c.a(jf9Var.r);
                hf9 hf9Var = jf9Var.d;
                hf9Var.getClass();
                hf9Var.postRunnable(new gf9(hf9Var, (byte) 1));
                jf9Var.d = null;
                break;
            default:
                jf9Var.c.q(jf9Var.y);
                break;
        }
    }
}
