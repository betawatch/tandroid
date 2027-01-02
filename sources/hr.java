// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hr extends gp4 {
    public final /* synthetic */ qr s;
    public final /* synthetic */ tr w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(tr trVar, tr trVar2, qr qrVar) {
        super(trVar2);
        this.w = trVar;
        this.s = qrVar;
    }

    @Override // gp4
    public final hia b() {
        return this.s;
    }

    @Override // gp4
    public final boolean c() {
        tr trVar = this.w;
        if (trVar.getInternalPopup().a()) {
            return true;
        }
        trVar.f.m(kr.b(trVar), kr.a(trVar));
        return true;
    }
}
