// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ g36 d;

    public /* synthetic */ ff6(pf6 pf6Var, String str, g36 g36Var, byte b) {
        this.a = b;
        this.b = pf6Var;
        this.c = str;
        this.d = g36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        g36 g36Var = this.d;
        String str = this.c;
        pf6 pf6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new ff6(pf6Var, str, g36Var, b2));
                break;
            default:
                zg7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                g36Var.run();
                pf6Var.Q = false;
                break;
        }
    }
}
