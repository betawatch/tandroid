// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n1d implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x1d b;

    public /* synthetic */ n1d(x1d x1dVar, byte b) {
        this.a = b;
        this.b = x1dVar;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        x1d x1dVar = this.b;
        switch (b) {
            case 0:
                x1dVar.q0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    x1dVar.f0 = wallettransaction.fee;
                    x1dVar.D0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                x1dVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    x1dVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        x1dVar.h = walletuseraddress.address;
                    }
                    wa waVar = x1dVar.a;
                    if (waVar != null) {
                        waVar.g3.O(true);
                    }
                    x1dVar.C0();
                    x1dVar.s0();
                    g1d g1dVar = x1dVar.w;
                    if (g1dVar != null) {
                        g1dVar.a(x1dVar.h, x1dVar.f);
                        break;
                    }
                } else {
                    x1dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                x1dVar.h0 = (String) obj;
                x1dVar.i0 = ((Boolean) obj2).booleanValue();
                x1dVar.Q.setText(x1dVar.h0);
                x1dVar.Q.setVisibility(TextUtils.isEmpty(x1dVar.h0) ? 8 : 0);
                x1dVar.E0();
                break;
            default:
                x1dVar.h0 = (String) obj;
                x1dVar.i0 = ((Boolean) obj2).booleanValue();
                x1dVar.Q.setText(x1dVar.h0);
                x1dVar.Q.setVisibility(TextUtils.isEmpty(x1dVar.h0) ? 8 : 0);
                x1dVar.E0();
                break;
        }
    }
}
