// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tq extends rs4 {
    public final /* synthetic */ cr s;
    public final /* synthetic */ fr w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq(fr frVar, fr frVar2, cr crVar) {
        super(frVar2);
        this.w = frVar;
        this.s = crVar;
    }

    @Override // rs4
    public final yta b() {
        return this.s;
    }

    @Override // rs4
    public final boolean c() {
        fr frVar = this.w;
        if (frVar.getInternalPopup().a()) {
            return true;
        }
        frVar.f.m(wq.b(frVar), wq.a(frVar));
        return true;
    }
}
