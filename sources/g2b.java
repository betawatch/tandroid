// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g2b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;

    public /* synthetic */ g2b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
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
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.K1();
                break;
            case 1:
                TL_stars.TL_starGiftUnique x1 = p4bVar.x1();
                if (s18.A(x1)) {
                    if (!p4bVar.c1()) {
                        s18.v(p4bVar.getContext(), p4bVar.a, p4bVar.H0, p4bVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(x1.fixed_sale));
                        break;
                    } else if (!s18.p(x1)) {
                        p4bVar.T1();
                        break;
                    } else {
                        p4bVar.U1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    p4bVar.e1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique x12 = p4bVar.x1();
                    if (x12 != null) {
                        if (x12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p4bVar.H0, p4bVar.getContext());
                            String a0 = fi6.a0(null, null, 2131749823, p4bVar.o1());
                            de deVar = alertDialog$Builder.a;
                            deVar.S = a0;
                            deVar.U = fi6.M0(2131749824, null);
                            alertDialog$Builder.j(fi6.M0(2131750383, null), new j2b(p4bVar, x12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(fi6.M0(2131752564, null), new gja((byte) 3));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            xa7 xa7Var = p4bVar.B2;
                            if (xa7Var != null && (message2 = xa7Var.k) != null) {
                                TLRPC.MessageAction messageAction = message2.action;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(p4bVar.a).getCurrentTime()) {
                                        g9b.k1(p4bVar.getContext(), p4bVar.a, null, new k2b(p4bVar, x12, objArr == true ? 1 : 0), p4bVar.H0);
                                        break;
                                    } else {
                                        Context context = p4bVar.getContext();
                                        xa7 xa7Var2 = p4bVar.B2;
                                        if (xa7Var2 != null && (message = xa7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction2 = message.action;
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                                p4bVar.s2(i2 - ConnectionsManager.getInstance(p4bVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift = p4bVar.z2;
                                        if (savedStarGift != null) {
                                            i2 = savedStarGift.can_resell_at;
                                        }
                                        p4bVar.s2(i2 - ConnectionsManager.getInstance(p4bVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift2 = p4bVar.z2;
                            i = savedStarGift2 != null ? savedStarGift2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(p4bVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 2:
                p4bVar.N1();
                break;
            case 3:
                p4bVar.a2();
                break;
            case 4:
                p4bVar.a2();
                break;
            case 5:
                p4bVar.onBackPressed();
                break;
            case 6:
                p4bVar.Q1(false);
                break;
            default:
                p4bVar.c2();
                break;
        }
    }
}
