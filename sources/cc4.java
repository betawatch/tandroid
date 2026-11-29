// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class cc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cc4(kc4 kc4Var, int i, byte b) {
        this.a = b;
        this.b = kc4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kc4 kc4Var = this.b;
        switch (b) {
            case 0:
                yc4 yc4Var = kc4Var.g0;
                if (yc4Var != null) {
                    yc4Var.b(kc4Var, i);
                }
                kc4Var.g();
                break;
            case 1:
                kc4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                kc4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                kc4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
