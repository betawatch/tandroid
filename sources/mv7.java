// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv7 implements pic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ rtb d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ mv7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, j65 j65Var, rtb rtbVar, b41 b41Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = j65Var;
        this.d = rtbVar;
        this.h = b41Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b;
        String a0;
        String M0;
        byte b2 = this.a;
        Object obj2 = this.h;
        Object obj3 = this.g;
        TLObject tLObject = this.f;
        Object obj4 = this.e;
        switch (b2) {
            case 0:
                String str = (String) obj;
                pd pdVar = new pd(3, null, this.b);
                pdVar.q(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new pc((byte) 0), new lv0(pdVar, (o75) obj3, (String) obj2, this.d, (byte) 14));
                break;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final j65 j65Var = (j65) obj3;
                final b41 b41Var = (b41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                if (j > 0) {
                    b = 0;
                    a0 = of6.a0(null, null, 2131749503, fy7.l(j), fy7.l(max));
                } else {
                    b = 0;
                    a0 = of6.a0(null, null, 2131749501, fy7.l(max));
                }
                SpannableStringBuilder T2 = ol.T2(a0);
                if (j > 0) {
                    String l = fy7.l(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = l;
                    M0 = of6.a0(null, null, 2131749502, objArr);
                } else {
                    M0 = of6.M0(2131749505, null);
                }
                TL_wallet.walletOnchainGiftActionOfferCancel walletonchaingiftactionoffercancel = new TL_wallet.walletOnchainGiftActionOfferCancel();
                walletonchaingiftactionoffercancel.offer_address = tL_messageActionStarGiftOnchainOffer.offer_address;
                int i = walletonchaingiftactionoffercancel.flags;
                walletonchaingiftactionoffercancel.flags = i | 2;
                walletonchaingiftactionoffercancel.price = tL_messageActionStarGiftOnchainOffer.amount;
                walletonchaingiftactionoffercancel.refund_amount = max;
                long j2 = tL_payments_starGiftOnchainOfferTx.fine;
                if (j2 > 0) {
                    walletonchaingiftactionoffercancel.flags = i | 6;
                    walletonchaingiftactionoffercancel.fine = j2;
                }
                TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
                j65Var.h = walletonchaingiftactionoffercancel;
                j65Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                sx7.j(j3, Long.MAX_VALUE);
                final rtb rtbVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, rtbVar, context);
                mx7 mx7Var = new mx7(zArr, j3, b3);
                pd pdVar2 = alertDialog$Builder.a;
                pdVar2.setOnDismissListener(mx7Var);
                pdVar2.S = of6.M0(2131749499, null);
                pdVar2.U = T2;
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                final int i2 = this.c;
                alertDialog$Builder.j(M0, new md() { // from class: nx7
                    @Override // md
                    public final void n(pd pdVar3, int i3) {
                        j65 j65Var2 = j65Var;
                        long j4 = j65Var2.b + longValue;
                        Context context2 = context;
                        int i4 = i2;
                        rtb rtbVar2 = rtbVar;
                        if (jx7.T0(context2, i4, rtbVar2, j4, 2131749568)) {
                            j11 g = pdVar3.g(i3, true, true);
                            g.d();
                            th7 th7Var = new th7(new boolean[1], g, pdVar3, (byte) 20);
                            zArr[0] = true;
                            HashSet hashSet = sx7.b;
                            long j5 = j3;
                            hashSet.add(Long.valueOf(j5));
                            sx7.j(j5, 300000L);
                            c.D(i4).s0(j65Var2, new eh1(j5, th7Var, context2, i4, rtbVar2, b41Var), new nac((Object) th7Var, j5, (TLObject) tL_messageActionStarGiftOnchainOffer, (byte) 5), new vt(j5, th7Var, (byte) 22));
                        }
                    }
                });
                alertDialog$Builder.o();
                break;
        }
    }

    public /* synthetic */ mv7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, o75 o75Var, String str, rtb rtbVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = o75Var;
        this.h = str;
        this.d = rtbVar;
    }
}
