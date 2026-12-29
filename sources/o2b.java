// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class o2b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ o2b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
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
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (!v4bVar.A2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (v4bVar.g3 != null || !v4bVar.B2(v4bVar.A1())) {
                            v4bVar.a2();
                            break;
                        } else {
                            v4bVar.f2();
                            break;
                        }
                    } else {
                        v4bVar.h1();
                        break;
                    }
                }
                break;
            case 1:
                v4bVar.S1();
                break;
            case 2:
                v4bVar.N1();
                break;
            case 3:
                TL_stars.TL_starGiftUnique A1 = v4bVar.A1();
                if (v38.B(A1)) {
                    if (!v4bVar.f1()) {
                        v38.v(v4bVar.getContext(), v4bVar.a, v4bVar.K0, v4bVar.i(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                        break;
                    } else if (!v38.p(A1)) {
                        v4bVar.W1();
                        break;
                    } else {
                        v4bVar.X1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    v4bVar.h1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique A12 = v4bVar.A1();
                    if (A12 != null) {
                        if (A12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar.K0, v4bVar.getContext());
                            alertDialog$Builder.a.V = fj6.a0(null, null, 2131749752, v4bVar.r1());
                            alertDialog$Builder.a.X = fj6.M0(2131749753, null);
                            alertDialog$Builder.j(fj6.M0(2131750312, null), new r2b(v4bVar, A12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), new xha((byte) 7));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            dc7 dc7Var = v4bVar.E2;
                            if (dc7Var != null && (message2 = dc7Var.k) != null) {
                                aec aecVar = message2.action;
                                if (aecVar instanceof ygc) {
                                    i = ((ygc) aecVar).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(v4bVar.a).getCurrentTime()) {
                                        l9b.r1(v4bVar.getContext(), v4bVar.a, null, new s2b(v4bVar, A12, objArr == true ? 1 : 0), v4bVar.K0);
                                        break;
                                    } else {
                                        Context context = v4bVar.getContext();
                                        dc7 dc7Var2 = v4bVar.E2;
                                        if (dc7Var2 != null && (message = dc7Var2.k) != null) {
                                            aec aecVar2 = message.action;
                                            if (aecVar2 instanceof ygc) {
                                                i2 = ((ygc) aecVar2).can_resell_at;
                                                v4bVar.z2(i2 - ConnectionsManager.getInstance(v4bVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        voc vocVar = v4bVar.C2;
                                        if (vocVar != null) {
                                            i2 = vocVar.can_resell_at;
                                        }
                                        v4bVar.z2(i2 - ConnectionsManager.getInstance(v4bVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            voc vocVar2 = v4bVar.C2;
                            i = vocVar2 != null ? vocVar2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(v4bVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 4:
                v4bVar.Q1();
                break;
            case 5:
                ic9 x = v4bVar.Z1.d[0].getImageReceiver().x();
                if (x != null && !x.m0) {
                    x.J(0, false, false);
                    x.D(false);
                    break;
                }
                break;
            case 6:
                v4bVar.T1(false);
                break;
            case 7:
                v4bVar.d2();
                break;
            default:
                v4bVar.d2();
                break;
        }
    }
}
