// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d8c implements ipa {
    public int a;
    public boolean b;
    public final /* synthetic */ e8c c;

    public d8c(e8c e8cVar) {
        this.c = e8cVar;
    }

    @Override // ipa
    public final void K(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > gl.M(20.0f)) {
            e8c e8cVar = this.c;
            if (e8cVar.h0) {
                return;
            }
            e8cVar.o0.r0 = false;
            e8cVar.h0 = true;
        }
    }
}
