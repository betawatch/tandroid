// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class u1d implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e2d b;

    public /* synthetic */ u1d(e2d e2dVar, byte b) {
        this.a = b;
        this.b = e2dVar;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        e2d e2dVar = this.b;
        switch (b) {
            case 0:
                e2dVar.q0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    e2dVar.f0 = wallettransaction.fee;
                    e2dVar.D0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                e2dVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    e2dVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        e2dVar.h = walletuseraddress.address;
                    }
                    ya yaVar = e2dVar.a;
                    if (yaVar != null) {
                        yaVar.h3.O(true);
                    }
                    e2dVar.C0();
                    e2dVar.s0();
                    n1d n1dVar = e2dVar.w;
                    if (n1dVar != null) {
                        n1dVar.a(e2dVar.h, e2dVar.f);
                        break;
                    }
                } else {
                    e2dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                e2dVar.h0 = (String) obj;
                e2dVar.i0 = ((Boolean) obj2).booleanValue();
                e2dVar.Q.setText(e2dVar.h0);
                e2dVar.Q.setVisibility(TextUtils.isEmpty(e2dVar.h0) ? 8 : 0);
                e2dVar.E0();
                break;
            default:
                e2dVar.h0 = (String) obj;
                e2dVar.i0 = ((Boolean) obj2).booleanValue();
                e2dVar.Q.setText(e2dVar.h0);
                e2dVar.Q.setVisibility(TextUtils.isEmpty(e2dVar.h0) ? 8 : 0);
                e2dVar.E0();
                break;
        }
    }
}
