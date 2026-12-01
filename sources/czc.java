// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class czc implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nzc b;

    public /* synthetic */ czc(nzc nzcVar, byte b) {
        this.a = b;
        this.b = nzcVar;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                nzcVar.p0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    nzcVar.f0 = wallettransaction.fee;
                    nzcVar.C0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                nzcVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    nzcVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        nzcVar.h = walletuseraddress.address;
                    }
                    va vaVar = nzcVar.a;
                    if (vaVar != null) {
                        vaVar.g3.O(true);
                    }
                    nzcVar.B0();
                    nzcVar.r0();
                    vyc vycVar = nzcVar.w;
                    if (vycVar != null) {
                        vycVar.a(nzcVar.h, nzcVar.f);
                        break;
                    }
                } else {
                    nzcVar.finishFragment();
                    break;
                }
                break;
            case 3:
                nzcVar.h0 = (String) obj;
                nzcVar.i0 = ((Boolean) obj2).booleanValue();
                nzcVar.Q.setText(nzcVar.h0);
                nzcVar.Q.setVisibility(TextUtils.isEmpty(nzcVar.h0) ? 8 : 0);
                nzcVar.D0();
                break;
            default:
                nzcVar.h0 = (String) obj;
                nzcVar.i0 = ((Boolean) obj2).booleanValue();
                nzcVar.Q.setText(nzcVar.h0);
                nzcVar.Q.setVisibility(TextUtils.isEmpty(nzcVar.h0) ? 8 : 0);
                nzcVar.D0();
                break;
        }
    }
}
