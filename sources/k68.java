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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k68 implements qhe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ krd d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ k68(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, roc rocVar, pe5 pe5Var, krd krdVar, x51 x51Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = rocVar;
        this.g = pe5Var;
        this.d = krdVar;
        this.h = x51Var;
    }

    @Override // qhe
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
                df dfVar = new df(3, null, this.b);
                dfVar.r(200L);
                r3d r3dVar = new r3d();
                ((String[]) obj4)[0] = str;
                r3dVar.match_code = str;
                r3dVar.url = ((jad) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(r3dVar, new oc((byte) 0), new ex0(dfVar, (vf5) obj3, (String) obj2, this.d, (byte) 14));
                break;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                roc rocVar = (roc) tLObject;
                final pe5 pe5Var = (pe5) obj3;
                final x51 x51Var = (x51) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = rocVar.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                if (j > 0) {
                    b = 0;
                    a0 = qo6.a0(null, null, 2131749411, u98.n(j), u98.n(max));
                } else {
                    b = 0;
                    a0 = qo6.a0(null, null, 2131749409, u98.n(max));
                }
                SpannableStringBuilder X2 = an.X2(a0);
                if (j > 0) {
                    String n = u98.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = qo6.a0(null, null, 2131749410, objArr);
                } else {
                    M0 = qo6.M0(2131749413, null);
                }
                TL_wallet.walletOnchainGiftActionOfferCancel walletonchaingiftactionoffercancel = new TL_wallet.walletOnchainGiftActionOfferCancel();
                walletonchaingiftactionoffercancel.offer_address = tL_messageActionStarGiftOnchainOffer.offer_address;
                int i = walletonchaingiftactionoffercancel.flags;
                walletonchaingiftactionoffercancel.flags = i | 2;
                walletonchaingiftactionoffercancel.price = tL_messageActionStarGiftOnchainOffer.amount;
                walletonchaingiftactionoffercancel.refund_amount = max;
                long j2 = rocVar.fine;
                if (j2 > 0) {
                    walletonchaingiftactionoffercancel.flags = i | 6;
                    walletonchaingiftactionoffercancel.fine = j2;
                }
                TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
                pe5Var.h = walletonchaingiftactionoffercancel;
                pe5Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                b98.j(j3, Long.MAX_VALUE);
                final krd krdVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, krdVar, context);
                u88 u88Var = new u88(zArr, j3, b3);
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.setOnDismissListener(u88Var);
                dfVar2.V = qo6.M0(2131749407, null);
                dfVar2.X = X2;
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                final int i2 = this.c;
                alertDialog$Builder.j(M0, new ve() { // from class: v88
                    @Override // ve
                    public final void o(df dfVar3, int i3) {
                        pe5 pe5Var2 = pe5Var;
                        long j4 = pe5Var2.b + longValue;
                        Context context2 = context;
                        int i4 = i2;
                        krd krdVar2 = krdVar;
                        if (s88.U0(context2, i4, krdVar2, j4, 2131749476)) {
                            f31 h = dfVar3.h(i3, true, true);
                            h.d();
                            rn7 rn7Var = new rn7(new boolean[1], h, dfVar3, (byte) 29);
                            zArr[0] = true;
                            HashSet hashSet = b98.b;
                            long j5 = j3;
                            hashSet.add(Long.valueOf(j5));
                            b98.j(j5, 300000L);
                            c.F(i4).w0(pe5Var2, new aj1(j5, rn7Var, context2, i4, krdVar2, x51Var), new z8e(rn7Var, j5, tL_messageActionStarGiftOnchainOffer, (byte) 5), new hv(j5, rn7Var, (byte) 23));
                        }
                    }
                });
                alertDialog$Builder.o();
                break;
        }
    }

    public /* synthetic */ k68(Context context, String[] strArr, jad jadVar, int i, vf5 vf5Var, String str, krd krdVar) {
        this.b = context;
        this.e = strArr;
        this.f = jadVar;
        this.c = i;
        this.g = vf5Var;
        this.h = str;
        this.d = krdVar;
    }
}
