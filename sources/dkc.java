// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dkc implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ikc b;

    public /* synthetic */ dkc(ikc ikcVar, byte b) {
        this.a = b;
        this.b = ikcVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        ikc ikcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                ikcVar.dismiss();
                break;
            default:
                ikcVar.e2 = (String) obj;
                fsa fsaVar = ikcVar.l2;
                bm.r(fsaVar);
                bm.g3(fsaVar, 350L);
                break;
        }
    }
}
