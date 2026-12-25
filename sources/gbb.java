// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class gbb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ gbb(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012c  */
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
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.S1();
                break;
            case 1:
                ndbVar.N1();
                break;
            case 2:
                TL_stars.TL_starGiftUnique A1 = ndbVar.A1();
                if (b98.B(A1)) {
                    if (!ndbVar.f1()) {
                        b98.v(ndbVar.getContext(), ndbVar.a, ndbVar.K0, ndbVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                        break;
                    } else if (!b98.p(A1)) {
                        ndbVar.W1();
                        break;
                    } else {
                        ndbVar.X1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    ndbVar.h1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique A12 = ndbVar.A1();
                    if (A12 != null) {
                        if (A12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ndbVar.K0, ndbVar.getContext());
                            alertDialog$Builder.a.V = uo6.a0(null, null, 2131749752, ndbVar.r1());
                            alertDialog$Builder.a.X = uo6.M0(2131749753, null);
                            alertDialog$Builder.j(uo6.M0(2131750312, null), new jbb(ndbVar, A12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), new wfa((byte) 8));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            qh7 qh7Var = ndbVar.E2;
                            if (qh7Var != null && (message2 = qh7Var.k) != null) {
                                TLRPC.MessageAction messageAction = message2.action;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(ndbVar.a).getCurrentTime()) {
                                        eib.r1(ndbVar.getContext(), ndbVar.a, null, new kbb(ndbVar, A12, objArr == true ? 1 : 0), ndbVar.K0);
                                        break;
                                    } else {
                                        Context context = ndbVar.getContext();
                                        qh7 qh7Var2 = ndbVar.E2;
                                        if (qh7Var2 != null && (message = qh7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction2 = message.action;
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                                ndbVar.z2(i2 - ConnectionsManager.getInstance(ndbVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift = ndbVar.C2;
                                        if (savedStarGift != null) {
                                            i2 = savedStarGift.can_resell_at;
                                        }
                                        ndbVar.z2(i2 - ConnectionsManager.getInstance(ndbVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift2 = ndbVar.C2;
                            i = savedStarGift2 != null ? savedStarGift2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(ndbVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 3:
                ndbVar.Q1();
                break;
            case 4:
                vi9 x = ndbVar.Z1.d[0].getImageReceiver().x();
                if (x != null && !x.m0) {
                    x.J(0, false, false);
                    x.D(false);
                    break;
                }
                break;
            case 5:
                ndbVar.d2();
                break;
            case 6:
                ndbVar.d2();
                break;
            case 7:
                ndbVar.onBackPressed();
                break;
            default:
                ndbVar.T1(false);
                break;
        }
    }
}
