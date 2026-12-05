// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class jib implements sn4 {
    public final /* synthetic */ bjb a;

    public jib(bjb bjbVar) {
        this.a = bjbVar;
    }

    @Override // sn4
    public final void setInvert(float f) {
        bjb bjbVar = this.a;
        pl.l3(bjbVar.n, f > 0.5f);
        pl.o3(bjbVar.n, f > 0.5f);
    }

    @Override // sn4
    public final void invalidate() {
    }
}
