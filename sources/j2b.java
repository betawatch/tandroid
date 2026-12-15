// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j2b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;

    public /* synthetic */ j2b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0112  */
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
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.K1();
                break;
            case 1:
                TL_stars.TL_starGiftUnique x1 = s4bVar.x1();
                if (v18.A(x1)) {
                    if (!s4bVar.c1()) {
                        v18.v(s4bVar.getContext(), s4bVar.a, s4bVar.H0, s4bVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(x1.fixed_sale));
                        break;
                    } else if (!v18.p(x1)) {
                        s4bVar.T1();
                        break;
                    } else {
                        s4bVar.U1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    s4bVar.e1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique x12 = s4bVar.x1();
                    if (x12 != null) {
                        if (x12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s4bVar.H0, s4bVar.getContext());
                            String a0 = hi6.a0(null, null, 2131749823, s4bVar.o1());
                            de deVar = alertDialog$Builder.a;
                            deVar.S = a0;
                            deVar.U = hi6.M0(2131749824, null);
                            alertDialog$Builder.j(hi6.M0(2131750383, null), new m2b(s4bVar, x12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(hi6.M0(2131752564, null), new jja((byte) 3));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            ab7 ab7Var = s4bVar.B2;
                            if (ab7Var != null && (message2 = ab7Var.k) != null) {
                                TLRPC.MessageAction messageAction = message2.action;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(s4bVar.a).getCurrentTime()) {
                                        j9b.k1(s4bVar.getContext(), s4bVar.a, null, new n2b(s4bVar, x12, objArr == true ? 1 : 0), s4bVar.H0);
                                        break;
                                    } else {
                                        Context context = s4bVar.getContext();
                                        ab7 ab7Var2 = s4bVar.B2;
                                        if (ab7Var2 != null && (message = ab7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction2 = message.action;
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                                s4bVar.s2(i2 - ConnectionsManager.getInstance(s4bVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift = s4bVar.z2;
                                        if (savedStarGift != null) {
                                            i2 = savedStarGift.can_resell_at;
                                        }
                                        s4bVar.s2(i2 - ConnectionsManager.getInstance(s4bVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift2 = s4bVar.z2;
                            i = savedStarGift2 != null ? savedStarGift2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(s4bVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 2:
                s4bVar.N1();
                break;
            case 3:
                s4bVar.a2();
                break;
            case 4:
                s4bVar.a2();
                break;
            case 5:
                s4bVar.onBackPressed();
                break;
            case 6:
                s4bVar.Q1(false);
                break;
            default:
                s4bVar.c2();
                break;
        }
    }
}
