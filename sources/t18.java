// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v18 b;
    public final /* synthetic */ px c;

    public /* synthetic */ t18(v18 v18Var, px pxVar, byte b) {
        this.a = b;
        this.b = v18Var;
        this.c = pxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        px pxVar = this.c;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
                v18Var.p(pxVar, true);
                break;
            default:
                v18Var.f.f(new t18(v18Var, pxVar, (byte) 0));
                break;
        }
    }
}
