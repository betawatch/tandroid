// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qpf extends vhf {
    public final /* synthetic */ erf n;

    public qpf(erf erfVar) {
        this.n = erfVar;
    }

    @Override // vhf
    public final String a() {
        ekf ekfVar = (ekf) this.n.a.get();
        return ekfVar == null ? "Completer object has been garbage collected, future will fail soon" : wx6.o("tag=[", String.valueOf(ekfVar.a), "]");
    }
}
