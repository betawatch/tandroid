// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;
    public final /* synthetic */ j2a c;
    public final /* synthetic */ String d;

    public /* synthetic */ kt7(nt7 nt7Var, j2a j2aVar, String str, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.c = j2aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        j2a j2aVar = this.c;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                j2aVar.dismiss();
                bm.g(str);
                m41.b0(nt7Var.a).i(kh6.M0(2131742785, null)).j();
                break;
            case 1:
                nt7Var.getClass();
                j2aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(nt7Var.a).i(kh6.M0(2131743253, null)).j();
                break;
            case 2:
                j2aVar.dismiss();
                bm.g(str);
                m41.b0(nt7Var.a).i(kh6.M0(2131752527, null)).j();
                break;
            default:
                j2aVar.dismiss();
                bm.g(str);
                m41.b0(nt7Var.a).i(kh6.M0(2131746001, null)).j();
                break;
        }
    }
}
