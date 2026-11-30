// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ bc4(jc4 jc4Var, int i, byte b) {
        this.a = b;
        this.b = jc4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jc4 jc4Var = this.b;
        switch (b) {
            case 0:
                xc4 xc4Var = jc4Var.g0;
                if (xc4Var != null) {
                    xc4Var.b(jc4Var, i);
                }
                jc4Var.g();
                break;
            case 1:
                jc4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                jc4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                jc4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
