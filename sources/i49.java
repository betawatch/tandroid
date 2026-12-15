// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m49 b;
    public final /* synthetic */ int c;

    public /* synthetic */ i49(m49 m49Var, int i, byte b) {
        this.a = b;
        this.b = m49Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        m49 m49Var = this.b;
        switch (b) {
            case 0:
                m49Var.b.f(i, m49Var.d.i(i));
                break;
            default:
                m49Var.b.f(i, m49Var.d.i(i));
                break;
        }
    }
}
