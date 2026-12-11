// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class e2d implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p2d b;

    public /* synthetic */ e2d(p2d p2dVar, byte b) {
        this.a = b;
        this.b = p2dVar;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        p2d p2dVar = this.b;
        switch (b) {
            case 0:
                p2dVar.r0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    p2dVar.f0 = wallettransaction.fee;
                    p2dVar.E0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                p2dVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    p2dVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        p2dVar.h = walletuseraddress.address;
                    }
                    ya yaVar = p2dVar.a;
                    if (yaVar != null) {
                        yaVar.h3.O(true);
                    }
                    p2dVar.D0();
                    p2dVar.t0();
                    x1d x1dVar = p2dVar.w;
                    if (x1dVar != null) {
                        x1dVar.a(p2dVar.h, p2dVar.f);
                        break;
                    }
                } else {
                    p2dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                p2dVar.h0 = (String) obj;
                p2dVar.i0 = ((Boolean) obj2).booleanValue();
                p2dVar.Q.setText(p2dVar.h0);
                p2dVar.Q.setVisibility(TextUtils.isEmpty(p2dVar.h0) ? 8 : 0);
                p2dVar.F0();
                break;
            default:
                p2dVar.h0 = (String) obj;
                p2dVar.i0 = ((Boolean) obj2).booleanValue();
                p2dVar.Q.setText(p2dVar.h0);
                p2dVar.Q.setVisibility(TextUtils.isEmpty(p2dVar.h0) ? 8 : 0);
                p2dVar.F0();
                break;
        }
    }
}
