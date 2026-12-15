// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l4d implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4d b;

    public /* synthetic */ l4d(v4d v4dVar, byte b) {
        this.a = b;
        this.b = v4dVar;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        v4d v4dVar = this.b;
        switch (b) {
            case 0:
                v4dVar.r0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    v4dVar.f0 = wallettransaction.fee;
                    v4dVar.E0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                v4dVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    v4dVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        v4dVar.h = walletuseraddress.address;
                    }
                    za zaVar = v4dVar.a;
                    if (zaVar != null) {
                        zaVar.h3.O(true);
                    }
                    v4dVar.D0();
                    v4dVar.t0();
                    d4d d4dVar = v4dVar.w;
                    if (d4dVar != null) {
                        d4dVar.a(v4dVar.h, v4dVar.f);
                        break;
                    }
                } else {
                    v4dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                v4dVar.h0 = (String) obj;
                v4dVar.i0 = ((Boolean) obj2).booleanValue();
                v4dVar.Q.setText(v4dVar.h0);
                v4dVar.Q.setVisibility(TextUtils.isEmpty(v4dVar.h0) ? 8 : 0);
                v4dVar.F0();
                break;
            default:
                v4dVar.h0 = (String) obj;
                v4dVar.i0 = ((Boolean) obj2).booleanValue();
                v4dVar.Q.setText(v4dVar.h0);
                v4dVar.Q.setVisibility(TextUtils.isEmpty(v4dVar.h0) ? 8 : 0);
                v4dVar.F0();
                break;
        }
    }
}
