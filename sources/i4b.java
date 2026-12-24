// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i4b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;

    public /* synthetic */ i4b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010e  */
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
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                if (!o6bVar.A2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (o6bVar.d3 != null || !o6bVar.B2(o6bVar.A1())) {
                            o6bVar.a2();
                            break;
                        } else {
                            o6bVar.f2();
                            break;
                        }
                    } else {
                        o6bVar.h1();
                        break;
                    }
                }
                break;
            case 1:
                o6bVar.S1();
                break;
            case 2:
                o6bVar.N1();
                break;
            case 3:
                TL_stars.TL_starGiftUnique A1 = o6bVar.A1();
                if (l38.B(A1)) {
                    if (!o6bVar.f1()) {
                        l38.v(o6bVar.getContext(), o6bVar.a, o6bVar.H0, o6bVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                        break;
                    } else if (!l38.p(A1)) {
                        o6bVar.W1();
                        break;
                    } else {
                        o6bVar.X1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    o6bVar.h1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique A12 = o6bVar.A1();
                    if (A12 != null) {
                        if (A12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                            String a0 = wi6.a0(null, null, 2131749786, o6bVar.r1());
                            de deVar = alertDialog$Builder.a;
                            deVar.S = a0;
                            deVar.U = wi6.M0(2131749787, null);
                            alertDialog$Builder.j(wi6.M0(2131750346, null), new l4b(o6bVar, A12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), new ila((byte) 3));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            fc7 fc7Var = o6bVar.B2;
                            if (fc7Var != null && (message2 = fc7Var.k) != null) {
                                TLRPC.MessageAction messageAction = message2.action;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(o6bVar.a).getCurrentTime()) {
                                        fbb.k1(o6bVar.getContext(), o6bVar.a, null, new m4b(o6bVar, A12, objArr == true ? 1 : 0), o6bVar.H0);
                                        break;
                                    } else {
                                        Context context = o6bVar.getContext();
                                        fc7 fc7Var2 = o6bVar.B2;
                                        if (fc7Var2 != null && (message = fc7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction2 = message.action;
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                                o6bVar.z2(i2 - ConnectionsManager.getInstance(o6bVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift = o6bVar.z2;
                                        if (savedStarGift != null) {
                                            i2 = savedStarGift.can_resell_at;
                                        }
                                        o6bVar.z2(i2 - ConnectionsManager.getInstance(o6bVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift2 = o6bVar.z2;
                            i = savedStarGift2 != null ? savedStarGift2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(o6bVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 4:
                o6bVar.Q1();
                break;
            case 5:
                o6bVar.d2();
                break;
            case 6:
                o6bVar.d2();
                break;
            case 7:
                o6bVar.onBackPressed();
                break;
            default:
                o6bVar.T1(false);
                break;
        }
    }
}
