// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ g5a c;
    public final /* synthetic */ String d;

    public /* synthetic */ qn1(zv1 zv1Var, g5a g5aVar, String str, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = g5aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        g5a g5aVar = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                g5aVar.dismiss();
                bm.g(str);
                j41.b0(zv1Var).i(wi6.M0(2131745927, null)).j();
                break;
            case 1:
                zv1Var.getClass();
                g5aVar.dismiss();
                bm.g(str);
                j41.b0(zv1Var).i(wi6.M0(2131742673, null)).j();
                break;
            case 2:
                g5aVar.dismiss();
                bm.g("@".concat(str));
                j41.b0(zv1Var).i(wi6.M0(2131743142, null)).j();
                break;
            default:
                g5aVar.dismiss();
                bm.g(str);
                j41.b0(zv1Var).i(wi6.M0(2131752528, null)).j();
                break;
        }
    }
}
