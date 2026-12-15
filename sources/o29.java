// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c39 b;
    public final /* synthetic */ int c;

    public /* synthetic */ o29(c39 c39Var, int i, byte b) {
        this.a = b;
        this.b = c39Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        c39 c39Var = this.b;
        switch (b) {
            case 0:
                c39Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = c39Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
