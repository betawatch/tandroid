// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjc b;
    public final /* synthetic */ String c;

    public /* synthetic */ rac(yjc yjcVar, String str, byte b) {
        this.a = b;
        this.b = yjcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                yjcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                yjcVar.a(null, str);
                break;
            case 2:
                yjcVar.a(null, str);
                break;
            default:
                yjcVar.a(null, str);
                break;
        }
    }
}
