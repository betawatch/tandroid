// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i39 b;
    public final /* synthetic */ int c;

    public /* synthetic */ u29(i39 i39Var, int i, byte b) {
        this.a = b;
        this.b = i39Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        i39 i39Var = this.b;
        switch (b) {
            case 0:
                i39Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = i39Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
