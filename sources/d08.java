// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_checkUrlAuthMatchCode;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d08 implements cqc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ k0c d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ d08(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, h95 h95Var, k0c k0cVar, j41 j41Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = h95Var;
        this.d = k0cVar;
        this.h = j41Var;
    }

    @Override // cqc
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
                de deVar = new de(3, null, this.b);
                deVar.r(200L);
                TLMethod_messages_checkUrlAuthMatchCode tLMethod_messages_checkUrlAuthMatchCode = new TLMethod_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tLMethod_messages_checkUrlAuthMatchCode.match_code = str;
                tLMethod_messages_checkUrlAuthMatchCode.url = ((TLMethod_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tLMethod_messages_checkUrlAuthMatchCode, new tc((byte) 0), new sv0(deVar, (la5) obj3, (String) obj2, this.d, (byte) 14));
                break;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final h95 h95Var = (h95) obj3;
                final j41 j41Var = (j41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                if (j > 0) {
                    b = 0;
                    a0 = wi6.a0(null, null, 2131749441, l38.n(j), l38.n(max));
                } else {
                    b = 0;
                    a0 = wi6.a0(null, null, 2131749439, l38.n(max));
                }
                SpannableStringBuilder W2 = bm.W2(a0);
                if (j > 0) {
                    String n = l38.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = wi6.a0(null, null, 2131749440, objArr);
                } else {
                    M0 = wi6.M0(2131749443, null);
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
                h95Var.h = walletonchaingiftactionoffercancel;
                h95Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                t28.j(j3, Long.MAX_VALUE);
                final k0c k0cVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, k0cVar, context);
                n28 n28Var = new n28(zArr, j3, b3);
                de deVar2 = alertDialog$Builder.a;
                deVar2.setOnDismissListener(n28Var);
                deVar2.S = wi6.M0(2131749437, null);
                deVar2.U = W2;
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                final int i2 = this.c;
                alertDialog$Builder.j(M0, new vd() { // from class: o28
                    @Override // vd
                    public final void u(de deVar3, int i3) {
                        h95 h95Var2 = h95Var;
                        long j4 = h95Var2.b + longValue;
                        Context context2 = context;
                        int i4 = i2;
                        k0c k0cVar2 = k0cVar;
                        if (k28.U0(context2, i4, k0cVar2, j4, 2131749506)) {
                            r11 h = deVar3.h(i3, true, true);
                            h.d();
                            ki7 ki7Var = new ki7(new boolean[1], h, deVar3, (byte) 28);
                            zArr[0] = true;
                            HashSet hashSet = t28.b;
                            long j5 = j3;
                            hashSet.add(Long.valueOf(j5));
                            t28.j(j5, 300000L);
                            c.F(i4).w0(h95Var2, new mh1(j5, ki7Var, context2, i4, k0cVar2, j41Var), new ohc((Object) ki7Var, j5, (TLObject) tL_messageActionStarGiftOnchainOffer, (byte) 5), new hu(j5, ki7Var, (byte) 24));
                        }
                    }
                });
                alertDialog$Builder.o();
                break;
        }
    }

    public /* synthetic */ d08(Context context, String[] strArr, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, int i, la5 la5Var, String str, k0c k0cVar) {
        this.b = context;
        this.e = strArr;
        this.f = tLMethod_messages_requestUrlAuth;
        this.c = i;
        this.g = la5Var;
        this.h = str;
        this.d = k0cVar;
    }
}
