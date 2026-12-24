// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ihd implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thd b;

    public /* synthetic */ ihd(thd thdVar, byte b) {
        this.a = b;
        this.b = thdVar;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        thd thdVar = this.b;
        switch (b) {
            case 0:
                thdVar.y0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    thdVar.i0 = wallettransaction.fee;
                    thdVar.L0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                thdVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    thdVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        thdVar.h = walletuseraddress.address;
                    }
                    za zaVar = thdVar.a;
                    if (zaVar != null) {
                        zaVar.j3.O(true);
                    }
                    thdVar.K0();
                    thdVar.A0();
                    bhd bhdVar = thdVar.w;
                    if (bhdVar != null) {
                        bhdVar.a(thdVar.h, thdVar.f);
                        break;
                    }
                } else {
                    thdVar.finishFragment();
                    break;
                }
                break;
            case 3:
                thdVar.k0 = (String) obj;
                thdVar.l0 = ((Boolean) obj2).booleanValue();
                thdVar.T.setText(thdVar.k0);
                thdVar.T.setVisibility(TextUtils.isEmpty(thdVar.k0) ? 8 : 0);
                thdVar.M0();
                break;
            default:
                thdVar.k0 = (String) obj;
                thdVar.l0 = ((Boolean) obj2).booleanValue();
                thdVar.T.setText(thdVar.k0);
                thdVar.T.setVisibility(TextUtils.isEmpty(thdVar.k0) ? 8 : 0);
                thdVar.M0();
                break;
        }
    }
}
