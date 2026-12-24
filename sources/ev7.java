// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv7 b;
    public final /* synthetic */ g5a c;
    public final /* synthetic */ String d;

    public /* synthetic */ ev7(hv7 hv7Var, g5a g5aVar, String str, byte b) {
        this.a = b;
        this.b = hv7Var;
        this.c = g5aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        g5a g5aVar = this.c;
        hv7 hv7Var = this.b;
        switch (b) {
            case 0:
                g5aVar.dismiss();
                bm.g(str);
                j41.b0(hv7Var.a).i(wi6.M0(2131742673, null)).j();
                break;
            case 1:
                hv7Var.getClass();
                g5aVar.dismiss();
                bm.g("@".concat(str));
                j41.b0(hv7Var.a).i(wi6.M0(2131743142, null)).j();
                break;
            case 2:
                g5aVar.dismiss();
                bm.g(str);
                j41.b0(hv7Var.a).i(wi6.M0(2131752528, null)).j();
                break;
            default:
                g5aVar.dismiss();
                bm.g(str);
                j41.b0(hv7Var.a).i(wi6.M0(2131745927, null)).j();
                break;
        }
    }
}
