// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo1 implements wfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ fo1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // wfe
    public final Object run() {
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                return qx1Var.getSimpleMenuOverlay();
            default:
                if (gl6.e(65536) && opd.c()) {
                    opd opdVar = qx1Var.C0;
                    if (opdVar == null || opdVar.e) {
                        if (qx1Var.getParentActivity() != null && opd.c() && qx1Var.E0 != null && qx1Var.q1 != null) {
                            opd opdVar2 = qx1Var.C0;
                            if (opdVar2 != null) {
                                an.F2(opdVar2);
                            }
                            opd opdVar3 = new opd(qx1Var.getParentActivity(), new wk1(qx1Var, r1, (byte) 5));
                            qx1Var.C0 = opdVar3;
                            opd[] opdVarArr = {opdVar3};
                            dw1 dw1Var = qx1Var.q1;
                            dw1Var.addView(opdVar3, dw1Var.indexOfChild(qx1Var.E0) + 1, hyg.c(-1.0f, -1));
                        }
                    }
                    return qx1Var.C0;
                }
                return null;
        }
    }
}
