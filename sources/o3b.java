// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o3b implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;

    public /* synthetic */ o3b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.X1();
                break;
            case 1:
                s4d.P0(o6bVar.a, o6bVar.H0, o6bVar.getContext());
                break;
            default:
                o6bVar.X1();
                break;
        }
    }
}
