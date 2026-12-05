// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qzc implements uu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vzc b;

    public /* synthetic */ qzc(vzc vzcVar, byte b) {
        this.a = b;
        this.b = vzcVar;
    }

    @Override // uu3
    public final void a(axa axaVar, float f, float f2) {
        byte b = this.a;
        vzc vzcVar = this.b;
        switch (b) {
            case 0:
                vzcVar.c.setScaleX(f);
                vzcVar.c.setScaleY(f);
                break;
            default:
                vzcVar.Q = f2;
                break;
        }
    }
}
