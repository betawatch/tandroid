// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sq extends es4 {
    public final /* synthetic */ br s;
    public final /* synthetic */ er w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq(er erVar, er erVar2, br brVar) {
        super(erVar2);
        this.w = erVar;
        this.s = brVar;
    }

    @Override // es4
    public final usa b() {
        return this.s;
    }

    @Override // es4
    public final boolean c() {
        er erVar = this.w;
        if (erVar.getInternalPopup().a()) {
            return true;
        }
        erVar.f.m(vq.b(erVar), vq.a(erVar));
        return true;
    }
}
