// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ th4 c;

    public /* synthetic */ kh4(String str, th4 th4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = th4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        th4 th4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                vh4 h = qh4.h(str);
                h.b();
                th4 th4Var2 = h.l;
                if (th4Var2 != null && th4Var2.c == th4Var.c) {
                    h.l = null;
                }
                h.b.add(th4Var);
                h.c();
                if (h.h) {
                    qh4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                break;
            default:
                vh4 h2 = qh4.h(str);
                h2.b();
                h2.l = th4Var;
                h2.c();
                break;
        }
    }
}
