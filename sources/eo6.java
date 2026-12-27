// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oo6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ cc6 d;

    public /* synthetic */ eo6(oo6 oo6Var, String str, cc6 cc6Var, byte b) {
        this.a = b;
        this.b = oo6Var;
        this.c = str;
        this.d = cc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        cc6 cc6Var = this.d;
        String str = this.c;
        oo6 oo6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new eo6(oo6Var, str, cc6Var, b2));
                break;
            default:
                wp7.g1().edit().putBoolean("langpack_patched" + str, true).apply();
                cc6Var.run();
                oo6Var.Q = false;
                break;
        }
    }
}
