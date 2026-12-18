// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uq extends ow4 {
    public final /* synthetic */ dr s;
    public final /* synthetic */ gr w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq(gr grVar, gr grVar2, dr drVar) {
        super(grVar2);
        this.w = grVar;
        this.s = drVar;
    }

    @Override // ow4
    public final u1b b() {
        return this.s;
    }

    @Override // ow4
    public final boolean c() {
        gr grVar = this.w;
        if (grVar.getInternalPopup().a()) {
            return true;
        }
        grVar.f.l(xq.b(grVar), xq.a(grVar));
        return true;
    }
}
