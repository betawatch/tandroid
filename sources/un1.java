// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ g3a c;
    public final /* synthetic */ String d;

    public /* synthetic */ un1(gw1 gw1Var, g3a g3aVar, String str, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = g3aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        g3a g3aVar = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                g3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(fi6.M0(2131745977, null)).j();
                break;
            case 1:
                gw1Var.getClass();
                g3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(fi6.M0(2131742754, null)).j();
                break;
            case 2:
                g3aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(gw1Var).i(fi6.M0(2131743223, null)).j();
                break;
            default:
                g3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(fi6.M0(2131752528, null)).j();
                break;
        }
    }
}
