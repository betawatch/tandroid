// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j4d implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4d b;

    public /* synthetic */ j4d(t4d t4dVar, byte b) {
        this.a = b;
        this.b = t4dVar;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        t4d t4dVar = this.b;
        switch (b) {
            case 0:
                t4dVar.r0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    t4dVar.f0 = wallettransaction.fee;
                    t4dVar.E0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                t4dVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    t4dVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        t4dVar.h = walletuseraddress.address;
                    }
                    za zaVar = t4dVar.a;
                    if (zaVar != null) {
                        zaVar.h3.O(true);
                    }
                    t4dVar.D0();
                    t4dVar.t0();
                    b4d b4dVar = t4dVar.w;
                    if (b4dVar != null) {
                        b4dVar.a(t4dVar.h, t4dVar.f);
                        break;
                    }
                } else {
                    t4dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                t4dVar.h0 = (String) obj;
                t4dVar.i0 = ((Boolean) obj2).booleanValue();
                t4dVar.Q.setText(t4dVar.h0);
                t4dVar.Q.setVisibility(TextUtils.isEmpty(t4dVar.h0) ? 8 : 0);
                t4dVar.F0();
                break;
            default:
                t4dVar.h0 = (String) obj;
                t4dVar.i0 = ((Boolean) obj2).booleanValue();
                t4dVar.Q.setText(t4dVar.h0);
                t4dVar.Q.setVisibility(TextUtils.isEmpty(t4dVar.h0) ? 8 : 0);
                t4dVar.F0();
                break;
        }
    }
}
