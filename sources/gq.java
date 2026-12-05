// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gq extends wr4 {
    public final /* synthetic */ pq s;
    public final /* synthetic */ sq w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq(sq sqVar, sq sqVar2, pq pqVar) {
        super(sqVar2);
        this.w = sqVar;
        this.s = pqVar;
    }

    @Override // wr4
    public final lra b() {
        return this.s;
    }

    @Override // wr4
    public final boolean c() {
        sq sqVar = this.w;
        if (sqVar.getInternalPopup().a()) {
            return true;
        }
        sqVar.f.m(jq.b(sqVar), jq.a(sqVar));
        return true;
    }
}
