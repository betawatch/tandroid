// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class el1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ll1 b;

    public /* synthetic */ el1(ll1 ll1Var, byte b) {
        this.a = b;
        this.b = ll1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        ll1 ll1Var = this.b;
        switch (b) {
            case 0:
                ll1Var.m0(view);
                break;
            case 1:
                ll1Var.w.n(ll1Var.y != null, new bl1(ll1Var, b2), new n1(ll1Var, (byte) 11), 0);
                ll1Var.N.I(0);
                ll1Var.N.L(43);
                ll1Var.h.d();
                break;
            case 2:
                if (!ll1Var.n0) {
                    ll1Var.r0();
                    break;
                } else if (ll1Var.e0) {
                    ll1Var.e0 = false;
                    ll1Var.t0();
                    break;
                }
                break;
            default:
                if (!ll1Var.e0) {
                    ll1Var.e0 = true;
                    ll1Var.t0();
                    break;
                }
                break;
        }
    }
}
