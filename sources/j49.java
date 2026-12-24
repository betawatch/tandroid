// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x49 b;
    public final /* synthetic */ int c;

    public /* synthetic */ j49(x49 x49Var, int i, byte b) {
        this.a = b;
        this.b = x49Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        x49 x49Var = this.b;
        switch (b) {
            case 0:
                x49Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = x49Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
