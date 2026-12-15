// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k2b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;

    public /* synthetic */ k2b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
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
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.K1();
                break;
            case 1:
                TL_stars.TL_starGiftUnique x1 = t4bVar.x1();
                if (w18.A(x1)) {
                    if (!t4bVar.c1()) {
                        w18.v(t4bVar.getContext(), t4bVar.a, t4bVar.H0, t4bVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(x1.fixed_sale));
                        break;
                    } else if (!w18.p(x1)) {
                        t4bVar.T1();
                        break;
                    } else {
                        t4bVar.U1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    t4bVar.e1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique x12 = t4bVar.x1();
                    if (x12 != null) {
                        if (x12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                            String a0 = ii6.a0(null, null, 2131749823, t4bVar.o1());
                            de deVar = alertDialog$Builder.a;
                            deVar.S = a0;
                            deVar.U = ii6.M0(2131749824, null);
                            alertDialog$Builder.j(ii6.M0(2131750383, null), new n2b(t4bVar, x12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(ii6.M0(2131752564, null), new kja((byte) 3));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            bb7 bb7Var = t4bVar.B2;
                            if (bb7Var != null && (message2 = bb7Var.k) != null) {
                                TLRPC.MessageAction messageAction = message2.action;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(t4bVar.a).getCurrentTime()) {
                                        k9b.k1(t4bVar.getContext(), t4bVar.a, null, new o2b(t4bVar, x12, objArr == true ? 1 : 0), t4bVar.H0);
                                        break;
                                    } else {
                                        Context context = t4bVar.getContext();
                                        bb7 bb7Var2 = t4bVar.B2;
                                        if (bb7Var2 != null && (message = bb7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction2 = message.action;
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                                t4bVar.s2(i2 - ConnectionsManager.getInstance(t4bVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift = t4bVar.z2;
                                        if (savedStarGift != null) {
                                            i2 = savedStarGift.can_resell_at;
                                        }
                                        t4bVar.s2(i2 - ConnectionsManager.getInstance(t4bVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift2 = t4bVar.z2;
                            i = savedStarGift2 != null ? savedStarGift2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(t4bVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 2:
                t4bVar.N1();
                break;
            case 3:
                t4bVar.a2();
                break;
            case 4:
                t4bVar.a2();
                break;
            case 5:
                t4bVar.onBackPressed();
                break;
            case 6:
                t4bVar.Q1(false);
                break;
            default:
                t4bVar.c2();
                break;
        }
    }
}
