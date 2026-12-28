// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class amf implements fw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gmf b;

    public /* synthetic */ amf(gmf gmfVar, byte b) {
        this.a = b;
        this.b = gmfVar;
    }

    @Override // fw3
    public final void a(xxa xxaVar, float f, float f2) {
        byte b = this.a;
        gmf gmfVar = this.b;
        switch (b) {
            case 0:
                gmfVar.C = f;
                gmfVar.a.invalidate();
                break;
            case 1:
                gmfVar.c0 = f;
                wh2 wh2Var = gmfVar.a;
                wh2Var.invalidate();
                if (wh2Var.getParent() instanceof View) {
                    ((View) wh2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                gmfVar.a0 = f;
                wh2 wh2Var2 = gmfVar.a;
                wh2Var2.invalidate();
                if (wh2Var2.getParent() instanceof View) {
                    ((View) wh2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
