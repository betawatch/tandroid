// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ dy8(sy8 sy8Var, int i, byte b) {
        this.a = b;
        this.b = sy8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        sy8 sy8Var = this.b;
        switch (b) {
            case 0:
                sy8Var.f.scrollBy(0, i);
                break;
            default:
                va vaVar = sy8Var.f;
                if (vaVar != null) {
                    vaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
