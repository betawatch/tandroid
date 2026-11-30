// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ l06 d;

    public /* synthetic */ jc6(sc6 sc6Var, String str, l06 l06Var, byte b) {
        this.a = b;
        this.b = sc6Var;
        this.c = str;
        this.d = l06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        l06 l06Var = this.d;
        String str = this.c;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new jc6(sc6Var, str, l06Var, b2));
                break;
            default:
                ce7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                l06Var.run();
                sc6Var.Q = false;
                break;
        }
    }
}
