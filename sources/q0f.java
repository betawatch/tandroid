// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q0f implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1f b;

    public /* synthetic */ q0f(c1f c1fVar, byte b) {
        this.a = b;
        this.b = c1fVar;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c1f c1fVar = this.b;
        switch (b) {
            case 0:
                c1fVar.y0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    c1fVar.i0 = wallettransaction.fee;
                    c1fVar.L0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                c1fVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    c1fVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        c1fVar.h = walletuseraddress.address;
                    }
                    za zaVar = c1fVar.a;
                    if (zaVar != null) {
                        zaVar.j3.O(true);
                    }
                    c1fVar.K0();
                    c1fVar.A0();
                    j0f j0fVar = c1fVar.w;
                    if (j0fVar != null) {
                        j0fVar.a(c1fVar.h, c1fVar.f);
                        break;
                    }
                } else {
                    c1fVar.finishFragment();
                    break;
                }
                break;
            case 3:
                c1fVar.k0 = (String) obj;
                c1fVar.l0 = ((Boolean) obj2).booleanValue();
                c1fVar.T.setText(c1fVar.k0);
                c1fVar.T.setVisibility(TextUtils.isEmpty(c1fVar.k0) ? 8 : 0);
                c1fVar.M0();
                break;
            default:
                c1fVar.k0 = (String) obj;
                c1fVar.l0 = ((Boolean) obj2).booleanValue();
                c1fVar.T.setText(c1fVar.k0);
                c1fVar.T.setVisibility(TextUtils.isEmpty(c1fVar.k0) ? 8 : 0);
                c1fVar.M0();
                break;
        }
    }
}
