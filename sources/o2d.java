// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o2d implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3d b;

    public /* synthetic */ o2d(a3d a3dVar, byte b) {
        this.a = b;
        this.b = a3dVar;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        a3d a3dVar = this.b;
        switch (b) {
            case 0:
                a3dVar.q0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    a3dVar.f0 = wallettransaction.fee;
                    a3dVar.D0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                a3dVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    a3dVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        a3dVar.h = walletuseraddress.address;
                    }
                    za zaVar = a3dVar.a;
                    if (zaVar != null) {
                        zaVar.h3.O(true);
                    }
                    a3dVar.C0();
                    a3dVar.s0();
                    h2d h2dVar = a3dVar.w;
                    if (h2dVar != null) {
                        h2dVar.a(a3dVar.h, a3dVar.f);
                        break;
                    }
                } else {
                    a3dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                a3dVar.h0 = (String) obj;
                a3dVar.i0 = ((Boolean) obj2).booleanValue();
                a3dVar.Q.setText(a3dVar.h0);
                a3dVar.Q.setVisibility(TextUtils.isEmpty(a3dVar.h0) ? 8 : 0);
                a3dVar.E0();
                break;
            default:
                a3dVar.h0 = (String) obj;
                a3dVar.i0 = ((Boolean) obj2).booleanValue();
                a3dVar.Q.setText(a3dVar.h0);
                a3dVar.Q.setVisibility(TextUtils.isEmpty(a3dVar.h0) ? 8 : 0);
                a3dVar.E0();
                break;
        }
    }
}
