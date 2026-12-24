// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ mc6 d;

    public /* synthetic */ no6(xo6 xo6Var, String str, mc6 mc6Var, byte b) {
        this.a = b;
        this.b = xo6Var;
        this.c = str;
        this.d = mc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        mc6 mc6Var = this.d;
        String str = this.c;
        xo6 xo6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new no6(xo6Var, str, mc6Var, b2));
                break;
            default:
                pq7.f1().edit().putBoolean("langpack_patched" + str, true).apply();
                mc6Var.run();
                xo6Var.Q = false;
                break;
        }
    }
}
