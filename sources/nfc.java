// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nfc implements iwa {
    public int a;
    public boolean b;
    public final /* synthetic */ ofc c;

    public nfc(ofc ofcVar) {
        this.c = ofcVar;
    }

    @Override // iwa
    public final void M(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > bm.M(20.0f)) {
            ofc ofcVar = this.c;
            if (ofcVar.V) {
                return;
            }
            ofcVar.f0.p0 = false;
            ofcVar.V = true;
        }
    }
}
