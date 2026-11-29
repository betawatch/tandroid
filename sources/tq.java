// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tq extends xp4 {
    public final /* synthetic */ cr s;
    public final /* synthetic */ fr w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq(fr frVar, fr frVar2, cr crVar) {
        super(frVar2);
        this.w = frVar;
        this.s = crVar;
    }

    @Override // xp4
    public final jna b() {
        return this.s;
    }

    @Override // xp4
    public final boolean c() {
        fr frVar = this.w;
        if (frVar.getInternalPopup().a()) {
            return true;
        }
        frVar.f.l(wq.b(frVar), wq.a(frVar));
        return true;
    }
}
