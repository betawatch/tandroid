// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tp extends xp4 {
    public final /* synthetic */ cq s;
    public final /* synthetic */ fq w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp(fq fqVar, fq fqVar2, cq cqVar) {
        super(fqVar2);
        this.w = fqVar;
        this.s = cqVar;
    }

    @Override // xp4
    public final hoa b() {
        return this.s;
    }

    @Override // xp4
    public final boolean c() {
        fq fqVar = this.w;
        if (fqVar.getInternalPopup().a()) {
            return true;
        }
        fqVar.f.l(wp.b(fqVar), wp.a(fqVar));
        return true;
    }
}
