// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ec6 d;

    public /* synthetic */ go6(qo6 qo6Var, String str, ec6 ec6Var, byte b) {
        this.a = b;
        this.b = qo6Var;
        this.c = str;
        this.d = ec6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ec6 ec6Var = this.d;
        String str = this.c;
        qo6 qo6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new go6(qo6Var, str, ec6Var, b2));
                break;
            default:
                kq7.g1().edit().putBoolean("langpack_patched" + str, true).apply();
                ec6Var.run();
                qo6Var.Q = false;
                break;
        }
    }
}
