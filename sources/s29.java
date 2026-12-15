// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g39 b;
    public final /* synthetic */ int c;

    public /* synthetic */ s29(g39 g39Var, int i, byte b) {
        this.a = b;
        this.b = g39Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        g39 g39Var = this.b;
        switch (b) {
            case 0:
                g39Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = g39Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
