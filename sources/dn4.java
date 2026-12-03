// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in4 b;
    public final /* synthetic */ an9 c;

    public /* synthetic */ dn4(in4 in4Var, an9 an9Var, byte b) {
        this.a = b;
        this.b = in4Var;
        this.c = an9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        an9 an9Var = this.c;
        in4 in4Var = this.b;
        in4Var.getClass();
        switch (b) {
            case 0:
                ol.e3(new dn4(in4Var, an9Var, (byte) 1), 320L);
                break;
            default:
                an9Var.a(new wl3(in4Var, (byte) 9));
                break;
        }
    }
}
