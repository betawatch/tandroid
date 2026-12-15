// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n4d implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x4d b;

    public /* synthetic */ n4d(x4d x4dVar, byte b) {
        this.a = b;
        this.b = x4dVar;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        x4d x4dVar = this.b;
        switch (b) {
            case 0:
                x4dVar.r0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    x4dVar.f0 = wallettransaction.fee;
                    x4dVar.E0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                x4dVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    x4dVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        x4dVar.h = walletuseraddress.address;
                    }
                    za zaVar = x4dVar.a;
                    if (zaVar != null) {
                        zaVar.h3.O(true);
                    }
                    x4dVar.D0();
                    x4dVar.t0();
                    f4d f4dVar = x4dVar.w;
                    if (f4dVar != null) {
                        f4dVar.a(x4dVar.h, x4dVar.f);
                        break;
                    }
                } else {
                    x4dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                x4dVar.h0 = (String) obj;
                x4dVar.i0 = ((Boolean) obj2).booleanValue();
                x4dVar.Q.setText(x4dVar.h0);
                x4dVar.Q.setVisibility(TextUtils.isEmpty(x4dVar.h0) ? 8 : 0);
                x4dVar.F0();
                break;
            default:
                x4dVar.h0 = (String) obj;
                x4dVar.i0 = ((Boolean) obj2).booleanValue();
                x4dVar.Q.setText(x4dVar.h0);
                x4dVar.Q.setVisibility(TextUtils.isEmpty(x4dVar.h0) ? 8 : 0);
                x4dVar.F0();
                break;
        }
    }
}
