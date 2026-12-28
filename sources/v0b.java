// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class v0b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;

    public /* synthetic */ v0b(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                if (!c3bVar.A2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (c3bVar.g3 != null || !c3bVar.B2(c3bVar.A1())) {
                            c3bVar.a2();
                            break;
                        } else {
                            c3bVar.f2();
                            break;
                        }
                    } else {
                        c3bVar.h1();
                        break;
                    }
                }
                break;
            case 1:
                c3bVar.S1();
                break;
            case 2:
                c3bVar.N1();
                break;
            case 3:
                TL_stars.TL_starGiftUnique A1 = c3bVar.A1();
                if (d28.B(A1)) {
                    if (!c3bVar.f1()) {
                        d28.v(c3bVar.getContext(), c3bVar.a, c3bVar.K0, c3bVar.i(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                        break;
                    } else if (!d28.p(A1)) {
                        c3bVar.W1();
                        break;
                    } else {
                        c3bVar.X1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    c3bVar.h1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique A12 = c3bVar.A1();
                    if (A12 != null) {
                        if (A12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                            alertDialog$Builder.a.V = ki6.a0(null, null, 2131749752, c3bVar.r1());
                            alertDialog$Builder.a.X = ki6.M0(2131749753, null);
                            alertDialog$Builder.j(ki6.M0(2131750312, null), new y0b(c3bVar, A12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), new t6a((byte) 8));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            xa7 xa7Var = c3bVar.E2;
                            if (xa7Var != null && (message2 = xa7Var.k) != null) {
                                ibc ibcVar = message2.action;
                                if (ibcVar instanceof gec) {
                                    i = ((gec) ibcVar).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(c3bVar.a).getCurrentTime()) {
                                        s7b.r1(c3bVar.getContext(), c3bVar.a, null, new z0b(c3bVar, A12, objArr == true ? 1 : 0), c3bVar.K0);
                                        break;
                                    } else {
                                        Context context = c3bVar.getContext();
                                        xa7 xa7Var2 = c3bVar.E2;
                                        if (xa7Var2 != null && (message = xa7Var2.k) != null) {
                                            ibc ibcVar2 = message.action;
                                            if (ibcVar2 instanceof gec) {
                                                i2 = ((gec) ibcVar2).can_resell_at;
                                                c3bVar.z2(i2 - ConnectionsManager.getInstance(c3bVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        dmc dmcVar = c3bVar.C2;
                                        if (dmcVar != null) {
                                            i2 = dmcVar.can_resell_at;
                                        }
                                        c3bVar.z2(i2 - ConnectionsManager.getInstance(c3bVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            dmc dmcVar2 = c3bVar.C2;
                            i = dmcVar2 != null ? dmcVar2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(c3bVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 4:
                c3bVar.Q1();
                break;
            case 5:
                pa9 x = c3bVar.Z1.d[0].getImageReceiver().x();
                if (x != null && !x.m0) {
                    x.J(0, false, false);
                    x.D(false);
                    break;
                }
                break;
            case 6:
                c3bVar.T1(false);
                break;
            case 7:
                c3bVar.d2();
                break;
            default:
                c3bVar.d2();
                break;
        }
    }
}
