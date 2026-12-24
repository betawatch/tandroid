// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t7d implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e8d b;

    public /* synthetic */ t7d(e8d e8dVar, byte b) {
        this.a = b;
        this.b = e8dVar;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        e8d e8dVar = this.b;
        switch (b) {
            case 0:
                e8dVar.r0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    e8dVar.f0 = wallettransaction.fee;
                    e8dVar.E0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                e8dVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    e8dVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        e8dVar.h = walletuseraddress.address;
                    }
                    za zaVar = e8dVar.a;
                    if (zaVar != null) {
                        zaVar.g3.O(true);
                    }
                    e8dVar.D0();
                    e8dVar.t0();
                    l7d l7dVar = e8dVar.w;
                    if (l7dVar != null) {
                        l7dVar.a(e8dVar.h, e8dVar.f);
                        break;
                    }
                } else {
                    e8dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                e8dVar.h0 = (String) obj;
                e8dVar.i0 = ((Boolean) obj2).booleanValue();
                e8dVar.Q.setText(e8dVar.h0);
                e8dVar.Q.setVisibility(TextUtils.isEmpty(e8dVar.h0) ? 8 : 0);
                e8dVar.F0();
                break;
            default:
                e8dVar.h0 = (String) obj;
                e8dVar.i0 = ((Boolean) obj2).booleanValue();
                e8dVar.Q.setText(e8dVar.h0);
                e8dVar.Q.setVisibility(TextUtils.isEmpty(e8dVar.h0) ? 8 : 0);
                e8dVar.F0();
                break;
        }
    }
}
