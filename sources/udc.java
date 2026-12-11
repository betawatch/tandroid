// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class udc implements ava {
    public int a;
    public boolean b;
    public final /* synthetic */ vdc c;

    public udc(vdc vdcVar) {
        this.c = vdcVar;
    }

    @Override // ava
    public final void M(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > am.M(20.0f)) {
            vdc vdcVar = this.c;
            if (vdcVar.U) {
                return;
            }
            vdcVar.e0.p0 = false;
            vdcVar.U = true;
        }
    }
}
