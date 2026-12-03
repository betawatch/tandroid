// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class pc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zc4 c;

    public /* synthetic */ pc4(String str, zc4 zc4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = zc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zc4 zc4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                bd4 h = wc4.h(str);
                h.b();
                zc4 zc4Var2 = h.l;
                if (zc4Var2 != null && zc4Var2.c == zc4Var.c) {
                    h.l = null;
                }
                h.b.add(zc4Var);
                h.c();
                if (h.h) {
                    wc4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                break;
            default:
                bd4 h2 = wc4.h(str);
                h2.b();
                h2.l = zc4Var;
                h2.c();
                break;
        }
    }
}
