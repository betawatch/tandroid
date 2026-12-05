// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class djc implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ijc b;

    public /* synthetic */ djc(ijc ijcVar, byte b) {
        this.a = b;
        this.b = ijcVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        ijc ijcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                ijcVar.dismiss();
                break;
            default:
                ijcVar.e2 = (String) obj;
                wqa wqaVar = ijcVar.l2;
                pl.r(wqaVar);
                pl.f3(wqaVar, 350L);
                break;
        }
    }
}
