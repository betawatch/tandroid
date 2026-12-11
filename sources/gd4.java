// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class gd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ qd4 c;

    public /* synthetic */ gd4(String str, qd4 qd4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = qd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd4 qd4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                sd4 h = nd4.h(str);
                h.b();
                qd4 qd4Var2 = h.l;
                if (qd4Var2 != null && qd4Var2.c == qd4Var.c) {
                    h.l = null;
                }
                h.b.add(qd4Var);
                h.c();
                if (h.h) {
                    nd4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                break;
            default:
                sd4 h2 = nd4.h(str);
                h2.b();
                h2.l = qd4Var;
                h2.c();
                break;
        }
    }
}
