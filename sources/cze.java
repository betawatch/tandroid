// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cze implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nze b;

    public /* synthetic */ cze(nze nzeVar, byte b) {
        this.a = b;
        this.b = nzeVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nze nzeVar = this.b;
        switch (b) {
            case 0:
                nzeVar.y0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    nzeVar.i0 = wallettransaction.fee;
                    nzeVar.L0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                nzeVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    nzeVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        nzeVar.h = walletuseraddress.address;
                    }
                    za zaVar = nzeVar.a;
                    if (zaVar != null) {
                        zaVar.j3.O(true);
                    }
                    nzeVar.K0();
                    nzeVar.A0();
                    vye vyeVar = nzeVar.w;
                    if (vyeVar != null) {
                        vyeVar.a(nzeVar.h, nzeVar.f);
                        break;
                    }
                } else {
                    nzeVar.finishFragment();
                    break;
                }
                break;
            case 3:
                nzeVar.k0 = (String) obj;
                nzeVar.l0 = ((Boolean) obj2).booleanValue();
                nzeVar.T.setText(nzeVar.k0);
                nzeVar.T.setVisibility(TextUtils.isEmpty(nzeVar.k0) ? 8 : 0);
                nzeVar.M0();
                break;
            default:
                nzeVar.k0 = (String) obj;
                nzeVar.l0 = ((Boolean) obj2).booleanValue();
                nzeVar.T.setText(nzeVar.k0);
                nzeVar.T.setVisibility(TextUtils.isEmpty(nzeVar.k0) ? 8 : 0);
                nzeVar.M0();
                break;
        }
    }
}
