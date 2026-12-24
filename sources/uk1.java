// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk1 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk1 b;

    public /* synthetic */ uk1(yk1 yk1Var, byte b) {
        this.a = b;
        this.b = yk1Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        yk1 yk1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof sbc) {
                    view.setBackgroundColor(l8c.u0(l8c.c5, yk1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof sbc) {
                    sbc sbcVar = (sbc) view;
                    sbcVar.setFallbackWallpaper(sbcVar.K.a.b ? null : yk1Var.w);
                    break;
                }
                break;
        }
    }
}
