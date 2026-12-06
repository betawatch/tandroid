// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class twc implements yu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ axc b;

    public /* synthetic */ twc(axc axcVar, byte b) {
        this.a = b;
        this.b = axcVar;
    }

    @Override // yu3
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        axc axcVar = this.b;
        switch (b) {
            case 0:
                axcVar.C = f;
                axcVar.a.invalidate();
                break;
            case 1:
                axcVar.c0 = f;
                km1 km1Var = axcVar.a;
                km1Var.invalidate();
                if (km1Var.getParent() instanceof View) {
                    ((View) km1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                axcVar.a0 = f;
                km1 km1Var2 = axcVar.a;
                km1Var2.invalidate();
                if (km1Var2.getParent() instanceof View) {
                    ((View) km1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
