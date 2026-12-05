// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class c65 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjc b;

    public /* synthetic */ c65(yjc yjcVar, byte b) {
        this.a = b;
        this.b = yjcVar;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                yjcVar.a((v65) obj, (String) obj2);
                break;
            default:
                yjcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
