// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class ub4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ec4 c;

    public /* synthetic */ ub4(String str, ec4 ec4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = ec4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ec4 ec4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                gc4 h = bc4.h(str);
                h.b();
                ec4 ec4Var2 = h.l;
                if (ec4Var2 != null && ec4Var2.c == ec4Var.c) {
                    h.l = null;
                }
                h.b.add(ec4Var);
                h.c();
                if (h.h) {
                    bc4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                break;
            default:
                gc4 h2 = bc4.h(str);
                h2.b();
                h2.l = ec4Var;
                h2.c();
                break;
        }
    }
}
