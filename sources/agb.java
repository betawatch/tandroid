// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class agb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngb b;

    public /* synthetic */ agb(ngb ngbVar, byte b) {
        this.a = b;
        this.b = ngbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ngb ngbVar = this.b;
        switch (b) {
            case 0:
                ngbVar.j1.f();
                break;
            case 1:
                ngbVar.j1.f();
                break;
            case 2:
                ngbVar.dismiss();
                uz6.e0(ngbVar.a).j2(ngbVar.getContext(), ngbVar.I1, 1, ngbVar.B1, false, false);
                break;
            case 3:
                pk7.u1(ngbVar.a).K3("stickers", ngbVar.B1, 1, null);
                break;
            default:
                ngbVar.dismiss();
                uz6.e0(ngbVar.a).j2(ngbVar.getContext(), ngbVar.I1, 1, ngbVar.B1, false, false);
                break;
        }
    }
}
