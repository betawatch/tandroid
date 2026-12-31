// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi1 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri1 b;

    public /* synthetic */ oi1(ri1 ri1Var, byte b) {
        this.a = b;
        this.b = ri1Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        ri1 ri1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof vxe) {
                    view.setBackgroundColor(ave.u0(ave.c5, ri1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof vxe) {
                    vxe vxeVar = (vxe) view;
                    vxeVar.setFallbackWallpaper(vxeVar.K.a.b ? null : ri1Var.w);
                    break;
                }
                break;
        }
    }
}
