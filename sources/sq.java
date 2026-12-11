// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sq extends cs4 {
    public final /* synthetic */ br s;
    public final /* synthetic */ er w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq(er erVar, er erVar2, br brVar) {
        super(erVar2);
        this.w = erVar;
        this.s = brVar;
    }

    @Override // cs4
    public final msa b() {
        return this.s;
    }

    @Override // cs4
    public final boolean c() {
        er erVar = this.w;
        if (erVar.getInternalPopup().a()) {
            return true;
        }
        erVar.f.m(vq.b(erVar), vq.a(erVar));
        return true;
    }
}
