// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class opc {
    public final /* synthetic */ xpc a;
    public final /* synthetic */ aqc b;

    public opc(aqc aqcVar, xpc xpcVar) {
        this.b = aqcVar;
        this.a = xpcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        aqc aqcVar = this.b;
        qpc qpcVar = aqcVar.n;
        if (z) {
            zn9 adapter = qpcVar.getAdapter();
            qnb qnbVar = aqcVar.w;
            if (adapter == qnbVar) {
                return;
            } else {
                qpcVar.setAdapter(qnbVar);
            }
        } else {
            zn9 adapter2 = qpcVar.getAdapter();
            zpc zpcVar = aqcVar.s;
            if (adapter2 == zpcVar) {
                return;
            } else {
                qpcVar.setAdapter(zpcVar);
            }
        }
        if (qpcVar.getAdapter().b() > 0) {
            aqcVar.r.h1(0, cn.M(58.0f) + (-qpcVar.getPaddingTop()) + aqcVar.I, false);
        }
    }
}
