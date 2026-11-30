// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eyc implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gyc b;
    public final /* synthetic */ fyc c;
    public final /* synthetic */ vxc d;

    public /* synthetic */ eyc(gyc gycVar, vxc vxcVar, fyc fycVar) {
        this.b = gycVar;
        this.d = vxcVar;
        this.c = fycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vxc vxcVar = this.d;
        fyc fycVar = this.c;
        gyc gycVar = this.b;
        switch (b) {
            case 0:
                if (vxcVar == null) {
                    if (fycVar.e == null) {
                        gycVar.e(fycVar);
                        break;
                    } else {
                        gycVar.c(fycVar);
                        break;
                    }
                } else {
                    gycVar.a(fycVar, vxcVar);
                    break;
                }
            default:
                gycVar.a(fycVar, vxcVar);
                break;
        }
    }

    public /* synthetic */ eyc(gyc gycVar, fyc fycVar, vxc vxcVar) {
        this.b = gycVar;
        this.c = fycVar;
        this.d = vxcVar;
    }
}
