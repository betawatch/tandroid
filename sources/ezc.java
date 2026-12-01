// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ezc implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pzc b;

    public /* synthetic */ ezc(pzc pzcVar, byte b) {
        this.a = b;
        this.b = pzcVar;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        pzc pzcVar = this.b;
        switch (b) {
            case 0:
                pzcVar.q0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    pzcVar.f0 = wallettransaction.fee;
                    pzcVar.D0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                pzcVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    pzcVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        pzcVar.h = walletuseraddress.address;
                    }
                    va vaVar = pzcVar.a;
                    if (vaVar != null) {
                        vaVar.g3.O(true);
                    }
                    pzcVar.C0();
                    pzcVar.s0();
                    xyc xycVar = pzcVar.w;
                    if (xycVar != null) {
                        xycVar.a(pzcVar.h, pzcVar.f);
                        break;
                    }
                } else {
                    pzcVar.finishFragment();
                    break;
                }
                break;
            case 3:
                pzcVar.h0 = (String) obj;
                pzcVar.i0 = ((Boolean) obj2).booleanValue();
                pzcVar.Q.setText(pzcVar.h0);
                pzcVar.Q.setVisibility(TextUtils.isEmpty(pzcVar.h0) ? 8 : 0);
                pzcVar.E0();
                break;
            default:
                pzcVar.h0 = (String) obj;
                pzcVar.i0 = ((Boolean) obj2).booleanValue();
                pzcVar.Q.setText(pzcVar.h0);
                pzcVar.Q.setVisibility(TextUtils.isEmpty(pzcVar.h0) ? 8 : 0);
                pzcVar.E0();
                break;
        }
    }
}
