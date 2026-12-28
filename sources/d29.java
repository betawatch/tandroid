// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q29 b;
    public final /* synthetic */ int c;

    public /* synthetic */ d29(q29 q29Var, int i, byte b) {
        this.a = b;
        this.b = q29Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        q29 q29Var = this.b;
        switch (b) {
            case 0:
                q29Var.f.scrollBy(0, i);
                break;
            default:
                xa xaVar = q29Var.f;
                if (xaVar != null) {
                    xaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
