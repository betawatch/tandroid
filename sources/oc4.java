// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class oc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ yc4 c;

    public /* synthetic */ oc4(String str, yc4 yc4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = yc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yc4 yc4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ad4 h = vc4.h(str);
                h.b();
                yc4 yc4Var2 = h.l;
                if (yc4Var2 != null && yc4Var2.c == yc4Var.c) {
                    h.l = null;
                }
                h.b.add(yc4Var);
                h.c();
                if (h.h) {
                    vc4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                break;
            default:
                ad4 h2 = vc4.h(str);
                h2.b();
                h2.l = yc4Var;
                h2.c();
                break;
        }
    }
}
