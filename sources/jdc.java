// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jdc {
    public final /* synthetic */ sdc a;
    public final /* synthetic */ vdc b;

    public jdc(vdc vdcVar, sdc sdcVar) {
        this.b = vdcVar;
        this.a = sdcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        vdc vdcVar = this.b;
        ldc ldcVar = vdcVar.n;
        if (z) {
            ie9 adapter = ldcVar.getAdapter();
            pcb pcbVar = vdcVar.w;
            if (adapter == pcbVar) {
                return;
            } else {
                ldcVar.setAdapter(pcbVar);
            }
        } else {
            ie9 adapter2 = ldcVar.getAdapter();
            udc udcVar = vdcVar.s;
            if (adapter2 == udcVar) {
                return;
            } else {
                ldcVar.setAdapter(udcVar);
            }
        }
        if (ldcVar.getAdapter().b() > 0) {
            vdcVar.r.h1(0, ul.M(58.0f) + (-ldcVar.getPaddingTop()) + vdcVar.F, false);
        }
    }
}
