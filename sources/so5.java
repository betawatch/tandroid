// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep5 b;

    public /* synthetic */ so5(ep5 ep5Var, byte b) {
        this.a = b;
        this.b = ep5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ep5 ep5Var = this.b;
        switch (b) {
            case 0:
                ep5Var.b0 = null;
                ep5Var.d0.b();
                ep5Var.h.b();
                ep5Var.t0();
                ep5Var.E0();
                ep5Var.F0();
                break;
            case 1:
                ep5Var.f.r.clearFocus();
                ep5Var.f.r.requestFocus();
                cn.I3(ep5Var.f.r);
                break;
            case 2:
                ep5Var.A0();
                break;
            case 3:
                ep5Var.z0(ep5Var.w0());
                break;
            default:
                ep5Var.z0(ep5Var.w0());
                break;
        }
    }
}
