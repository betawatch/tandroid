// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class gq extends or4 {
    public final /* synthetic */ pq s;
    public final /* synthetic */ sq w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq(sq sqVar, sq sqVar2, pq pqVar) {
        super(sqVar2);
        this.w = sqVar;
        this.s = pqVar;
    }

    @Override // or4
    public final fqa b() {
        return this.s;
    }

    @Override // or4
    public final boolean c() {
        sq sqVar = this.w;
        if (sqVar.getInternalPopup().a()) {
            return true;
        }
        sqVar.f.m(jq.b(sqVar), jq.a(sqVar));
        return true;
    }
}
