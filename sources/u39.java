// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class u39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i49 b;
    public final /* synthetic */ int c;

    public /* synthetic */ u39(i49 i49Var, int i, byte b) {
        this.a = b;
        this.b = i49Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        i49 i49Var = this.b;
        switch (b) {
            case 0:
                i49Var.f.scrollBy(0, i);
                break;
            default:
                xa xaVar = i49Var.f;
                if (xaVar != null) {
                    xaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
