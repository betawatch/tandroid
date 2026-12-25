// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class agd implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kgd b;

    public /* synthetic */ agd(kgd kgdVar, byte b) {
        this.a = b;
        this.b = kgdVar;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        kgd kgdVar = this.b;
        switch (b) {
            case 0:
                kgdVar.y0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    kgdVar.i0 = wallettransaction.fee;
                    kgdVar.L0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                kgdVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    kgdVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        kgdVar.h = walletuseraddress.address;
                    }
                    za zaVar = kgdVar.a;
                    if (zaVar != null) {
                        zaVar.j3.O(true);
                    }
                    kgdVar.K0();
                    kgdVar.A0();
                    tfd tfdVar = kgdVar.w;
                    if (tfdVar != null) {
                        tfdVar.a(kgdVar.h, kgdVar.f);
                        break;
                    }
                } else {
                    kgdVar.finishFragment();
                    break;
                }
                break;
            case 3:
                kgdVar.k0 = (String) obj;
                kgdVar.l0 = ((Boolean) obj2).booleanValue();
                kgdVar.T.setText(kgdVar.k0);
                kgdVar.T.setVisibility(TextUtils.isEmpty(kgdVar.k0) ? 8 : 0);
                kgdVar.M0();
                break;
            default:
                kgdVar.k0 = (String) obj;
                kgdVar.l0 = ((Boolean) obj2).booleanValue();
                kgdVar.T.setText(kgdVar.k0);
                kgdVar.T.setVisibility(TextUtils.isEmpty(kgdVar.k0) ? 8 : 0);
                kgdVar.M0();
                break;
        }
    }
}
