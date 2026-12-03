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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv7 implements qic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ nv7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, l65 l65Var, stb stbVar, c41 c41Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = l65Var;
        this.d = stbVar;
        this.h = c41Var;
    }

    @Override // qic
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
                qd qdVar = new qd(3, null, this.b);
                qdVar.q(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new qc((byte) 0), new mv0(qdVar, (q75) obj3, (String) obj2, this.d, (byte) 14));
                break;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final l65 l65Var = (l65) obj3;
                final c41 c41Var = (c41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                if (j > 0) {
                    b = 0;
                    a0 = qf6.a0(null, null, 2131749503, gy7.l(j), gy7.l(max));
                } else {
                    b = 0;
                    a0 = qf6.a0(null, null, 2131749501, gy7.l(max));
                }
                SpannableStringBuilder U2 = pl.U2(a0);
                if (j > 0) {
                    String l = gy7.l(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = l;
                    M0 = qf6.a0(null, null, 2131749502, objArr);
                } else {
                    M0 = qf6.M0(2131749505, null);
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
                l65Var.h = walletonchaingiftactionoffercancel;
                l65Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                tx7.j(j3, Long.MAX_VALUE);
                final stb stbVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, stbVar, context);
                nx7 nx7Var = new nx7(zArr, j3, b3);
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.setOnDismissListener(nx7Var);
                qdVar2.S = qf6.M0(2131749499, null);
                qdVar2.U = U2;
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                final int i2 = this.c;
                alertDialog$Builder.j(M0, new nd() { // from class: ox7
                    @Override // nd
                    public final void n(qd qdVar3, int i3) {
                        l65 l65Var2 = l65Var;
                        long j4 = l65Var2.b + longValue;
                        Context context2 = context;
                        int i4 = i2;
                        stb stbVar2 = stbVar;
                        if (kx7.T0(context2, i4, stbVar2, j4, 2131749568)) {
                            k11 g = qdVar3.g(i3, true, true);
                            g.d();
                            vh7 vh7Var = new vh7(new boolean[1], g, qdVar3, (byte) 20);
                            zArr[0] = true;
                            HashSet hashSet = tx7.b;
                            long j5 = j3;
                            hashSet.add(Long.valueOf(j5));
                            tx7.j(j5, 300000L);
                            c.D(i4).s0(l65Var2, new fh1(j5, vh7Var, context2, i4, stbVar2, c41Var), new oac((Object) vh7Var, j5, (TLObject) tL_messageActionStarGiftOnchainOffer, (byte) 5), new wt(j5, vh7Var, (byte) 22));
                        }
                    }
                });
                alertDialog$Builder.o();
                break;
        }
    }

    public /* synthetic */ nv7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, q75 q75Var, String str, stb stbVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = q75Var;
        this.h = str;
        this.d = stbVar;
    }
}
