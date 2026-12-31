// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hr extends ar4 {
    public final /* synthetic */ qr s;
    public final /* synthetic */ tr w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(tr trVar, tr trVar2, qr qrVar) {
        super(trVar2);
        this.w = trVar;
        this.s = qrVar;
    }

    @Override // ar4
    public final dna b() {
        return this.s;
    }

    @Override // ar4
    public final boolean c() {
        tr trVar = this.w;
        if (trVar.getInternalPopup().a()) {
            return true;
        }
        trVar.f.n(kr.b(trVar), kr.a(trVar));
        return true;
    }
}
