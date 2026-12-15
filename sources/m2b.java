// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m2b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ m2b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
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
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.K1();
                break;
            case 1:
                TL_stars.TL_starGiftUnique x1 = v4bVar.x1();
                if (y18.A(x1)) {
                    if (!v4bVar.c1()) {
                        y18.v(v4bVar.getContext(), v4bVar.a, v4bVar.H0, v4bVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(x1.fixed_sale));
                        break;
                    } else if (!y18.p(x1)) {
                        v4bVar.T1();
                        break;
                    } else {
                        v4bVar.U1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    v4bVar.e1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique x12 = v4bVar.x1();
                    if (x12 != null) {
                        if (x12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar.H0, v4bVar.getContext());
                            String a0 = ki6.a0(null, null, 2131749823, v4bVar.o1());
                            de deVar = alertDialog$Builder.a;
                            deVar.S = a0;
                            deVar.U = ki6.M0(2131749824, null);
                            alertDialog$Builder.j(ki6.M0(2131750383, null), new p2b(v4bVar, x12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(ki6.M0(2131752564, null), new mja((byte) 3));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            db7 db7Var = v4bVar.B2;
                            if (db7Var != null && (message2 = db7Var.k) != null) {
                                TLRPC.MessageAction messageAction = message2.action;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(v4bVar.a).getCurrentTime()) {
                                        m9b.k1(v4bVar.getContext(), v4bVar.a, null, new q2b(v4bVar, x12, objArr == true ? 1 : 0), v4bVar.H0);
                                        break;
                                    } else {
                                        Context context = v4bVar.getContext();
                                        db7 db7Var2 = v4bVar.B2;
                                        if (db7Var2 != null && (message = db7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction2 = message.action;
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                                v4bVar.s2(i2 - ConnectionsManager.getInstance(v4bVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift = v4bVar.z2;
                                        if (savedStarGift != null) {
                                            i2 = savedStarGift.can_resell_at;
                                        }
                                        v4bVar.s2(i2 - ConnectionsManager.getInstance(v4bVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift2 = v4bVar.z2;
                            i = savedStarGift2 != null ? savedStarGift2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(v4bVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 2:
                v4bVar.N1();
                break;
            case 3:
                v4bVar.a2();
                break;
            case 4:
                v4bVar.a2();
                break;
            case 5:
                v4bVar.onBackPressed();
                break;
            case 6:
                v4bVar.Q1(false);
                break;
            default:
                v4bVar.c2();
                break;
        }
    }
}
