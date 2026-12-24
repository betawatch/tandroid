// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tq extends ss4 {
    public final /* synthetic */ cr s;
    public final /* synthetic */ fr w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq(fr frVar, fr frVar2, cr crVar) {
        super(frVar2);
        this.w = frVar;
        this.s = crVar;
    }

    @Override // ss4
    public final sva b() {
        return this.s;
    }

    @Override // ss4
    public final boolean c() {
        fr frVar = this.w;
        if (frVar.getInternalPopup().a()) {
            return true;
        }
        frVar.f.l(wq.b(frVar), wq.a(frVar));
        return true;
    }
}
