// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class neb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oeb b;

    public /* synthetic */ neb(oeb oebVar, byte b) {
        this.a = b;
        this.b = oebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oeb oebVar = this.b;
        switch (b) {
            case 0:
                peb pebVar = oebVar.v;
                pebVar.s = 0;
                pebVar.requestLayout();
                qeb qebVar = pebVar.L;
                qebVar.L(qebVar.getWidth(), qebVar.getHeight());
                qebVar.requestLayout();
                break;
            case 1:
                peb pebVar2 = oebVar.v;
                pebVar2.s = 0;
                pebVar2.requestLayout();
                qeb qebVar2 = pebVar2.L;
                qebVar2.L(qebVar2.getWidth(), qebVar2.getHeight());
                qebVar2.requestLayout();
                break;
            case 2:
                oebVar.v.post(new neb(oebVar, (byte) 3));
                break;
            default:
                oebVar.v.y = true;
                break;
        }
    }
}
