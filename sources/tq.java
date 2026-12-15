// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
    public final zta b() {
        return this.s;
    }

    @Override // ss4
    public final boolean c() {
        fr frVar = this.w;
        if (frVar.getInternalPopup().a()) {
            return true;
        }
        frVar.f.m(wq.b(frVar), wq.a(frVar));
        return true;
    }
}
