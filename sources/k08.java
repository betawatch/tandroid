// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class k08 implements ubf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ule d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ k08(Context context, int i, vgc vgcVar, mid midVar, na5 na5Var, ule uleVar, v41 v41Var) {
        this.b = context;
        this.c = i;
        this.e = vgcVar;
        this.f = midVar;
        this.g = na5Var;
        this.d = uleVar;
        this.h = v41Var;
    }

    @Override // ubf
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
                ze zeVar = new ze(3, null, this.b);
                zeVar.r(200L);
                oyd oydVar = new oyd();
                ((String[]) obj4)[0] = str;
                oydVar.match_code = str;
                oydVar.url = ((e5e) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(oydVar, new lc((byte) 0), new ew0(zeVar, (sb5) obj3, (String) obj2, this.d, (byte) 14));
                break;
            default:
                final vgc vgcVar = (vgc) obj4;
                mid midVar = (mid) tLObject;
                final na5 na5Var = (na5) obj3;
                final v41 v41Var = (v41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = midVar.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, vgcVar.amount - j);
                if (j > 0) {
                    b = 0;
                    a0 = fj6.a0(null, null, 2131749411, v38.n(j), v38.n(max));
                } else {
                    b = 0;
                    a0 = fj6.a0(null, null, 2131749409, v38.n(max));
                }
                SpannableStringBuilder X2 = nm.X2(a0);
                if (j > 0) {
                    String n = v38.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = fj6.a0(null, null, 2131749410, objArr);
                } else {
                    M0 = fj6.M0(2131749413, null);
                }
                TL_wallet.walletOnchainGiftActionOfferCancel walletonchaingiftactionoffercancel = new TL_wallet.walletOnchainGiftActionOfferCancel();
                walletonchaingiftactionoffercancel.offer_address = vgcVar.offer_address;
                int i = walletonchaingiftactionoffercancel.flags;
                walletonchaingiftactionoffercancel.flags = i | 2;
                walletonchaingiftactionoffercancel.price = vgcVar.amount;
                walletonchaingiftactionoffercancel.refund_amount = max;
                long j2 = midVar.fine;
                if (j2 > 0) {
                    walletonchaingiftactionoffercancel.flags = i | 6;
                    walletonchaingiftactionoffercancel.fine = j2;
                }
                TL_stars.StarGift starGift = vgcVar.gift;
                na5Var.h = walletonchaingiftactionoffercancel;
                na5Var.i = starGift;
                final long j3 = vgcVar.offer_id;
                final boolean[] zArr = new boolean[1];
                d38.j(j3, Long.MAX_VALUE);
                final ule uleVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, uleVar, context);
                y28 y28Var = new y28(zArr, j3, b3);
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.setOnDismissListener(y28Var);
                zeVar2.V = fj6.M0(2131749407, null);
                zeVar2.X = X2;
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                final int i2 = this.c;
                alertDialog$Builder.j(M0, new re() { // from class: z28
                    @Override // re
                    public final void u(ze zeVar3, int i3) {
                        na5 na5Var2 = na5Var;
                        long j4 = na5Var2.b + longValue;
                        Context context2 = context;
                        int i4 = i2;
                        ule uleVar2 = uleVar;
                        if (u28.U0(context2, i4, uleVar2, j4, 2131749476)) {
                            e21 h = zeVar3.h(i3, true, true);
                            h.d();
                            s28 s28Var = new s28(new boolean[1], h, zeVar3, (byte) 1);
                            zArr[0] = true;
                            HashSet hashSet = d38.b;
                            long j5 = j3;
                            hashSet.add(Long.valueOf(j5));
                            d38.j(j5, 300000L);
                            c.F(i4).w0(na5Var2, new oh1(j5, s28Var, context2, i4, uleVar2, v41Var), new i3f(s28Var, j5, vgcVar, (byte) 5), new tu(j5, s28Var, (byte) 23));
                        }
                    }
                });
                alertDialog$Builder.o();
                break;
        }
    }

    public /* synthetic */ k08(Context context, String[] strArr, e5e e5eVar, int i, sb5 sb5Var, String str, ule uleVar) {
        this.b = context;
        this.e = strArr;
        this.f = e5eVar;
        this.c = i;
        this.g = sb5Var;
        this.h = str;
        this.d = uleVar;
    }
}
