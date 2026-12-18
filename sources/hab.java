// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hab implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    public /* synthetic */ hab(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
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
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.Q1();
                break;
            case 1:
                pcbVar.L1();
                break;
            case 2:
                TL_stars.TL_starGiftUnique y1 = pcbVar.y1();
                if (j88.A(y1)) {
                    if (!pcbVar.d1()) {
                        j88.v(pcbVar.getContext(), pcbVar.a, pcbVar.K0, pcbVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(y1.fixed_sale));
                        break;
                    } else if (!j88.p(y1)) {
                        pcbVar.U1();
                        break;
                    } else {
                        pcbVar.V1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    pcbVar.f1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique y12 = pcbVar.y1();
                    if (y12 != null) {
                        if (y12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pcbVar.K0, pcbVar.getContext());
                            String a0 = on6.a0(null, null, 2131749799, pcbVar.p1());
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = a0;
                            eeVar.X = on6.M0(2131749800, null);
                            alertDialog$Builder.j(on6.M0(2131750359, null), new lab(pcbVar, y12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(on6.M0(2131752564, null), new ffa((byte) 8));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            ug7 ug7Var = pcbVar.E2;
                            if (ug7Var != null && (message2 = ug7Var.k) != null) {
                                TLRPC.MessageAction messageAction = message2.action;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(pcbVar.a).getCurrentTime()) {
                                        fhb.r1(pcbVar.getContext(), pcbVar.a, null, new mab(pcbVar, y12, objArr == true ? 1 : 0), pcbVar.K0);
                                        break;
                                    } else {
                                        Context context = pcbVar.getContext();
                                        ug7 ug7Var2 = pcbVar.E2;
                                        if (ug7Var2 != null && (message = ug7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction2 = message.action;
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                                pcbVar.v2(i2 - ConnectionsManager.getInstance(pcbVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift = pcbVar.C2;
                                        if (savedStarGift != null) {
                                            i2 = savedStarGift.can_resell_at;
                                        }
                                        pcbVar.v2(i2 - ConnectionsManager.getInstance(pcbVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift2 = pcbVar.C2;
                            i = savedStarGift2 != null ? savedStarGift2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(pcbVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 3:
                pcbVar.O1();
                break;
            case 4:
                pcbVar.b2();
                break;
            case 5:
                pcbVar.b2();
                break;
            case 6:
                pcbVar.onBackPressed();
                break;
            case 7:
                pcbVar.R1(false);
                break;
            default:
                pcbVar.d2();
                break;
        }
    }
}
