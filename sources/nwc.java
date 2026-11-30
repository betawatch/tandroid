// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nwc implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zwc b;

    public /* synthetic */ nwc(zwc zwcVar, byte b) {
        this.a = b;
        this.b = zwcVar;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zwc zwcVar = this.b;
        switch (b) {
            case 0:
                zwcVar.o0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    zwcVar.f0 = wallettransaction.fee;
                    zwcVar.C0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                zwcVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    zwcVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        zwcVar.h = walletuseraddress.address;
                    }
                    va vaVar = zwcVar.a;
                    if (vaVar != null) {
                        vaVar.g3.O(true);
                    }
                    zwcVar.B0();
                    zwcVar.q0();
                    gwc gwcVar = zwcVar.w;
                    if (gwcVar != null) {
                        gwcVar.a(zwcVar.h, zwcVar.f);
                        break;
                    }
                } else {
                    zwcVar.finishFragment();
                    break;
                }
                break;
            case 3:
                zwcVar.h0 = (String) obj;
                zwcVar.i0 = ((Boolean) obj2).booleanValue();
                zwcVar.Q.setText(zwcVar.h0);
                zwcVar.Q.setVisibility(TextUtils.isEmpty(zwcVar.h0) ? 8 : 0);
                zwcVar.D0();
                break;
            default:
                zwcVar.h0 = (String) obj;
                zwcVar.i0 = ((Boolean) obj2).booleanValue();
                zwcVar.Q.setText(zwcVar.h0);
                zwcVar.Q.setVisibility(TextUtils.isEmpty(zwcVar.h0) ? 8 : 0);
                zwcVar.D0();
                break;
        }
    }
}
