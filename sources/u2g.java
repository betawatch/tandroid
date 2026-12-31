// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class u2g implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3g b;

    public /* synthetic */ u2g(e3g e3gVar, byte b) {
        this.a = b;
        this.b = e3gVar;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        e3g e3gVar = this.b;
        switch (b) {
            case 0:
                e3gVar.x0((mcd) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    e3gVar.i0 = wallettransaction.fee;
                    e3gVar.L0();
                    break;
                }
                break;
            case 2:
                mcd mcdVar = (mcd) obj;
                e3gVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    e3gVar.e = mcdVar;
                    if (mcdVar != null) {
                        e3gVar.h = mcdVar.address;
                    }
                    za zaVar = e3gVar.a;
                    if (zaVar != null) {
                        zaVar.j3.O(true);
                    }
                    e3gVar.K0();
                    e3gVar.z0();
                    n2g n2gVar = e3gVar.w;
                    if (n2gVar != null) {
                        n2gVar.a(e3gVar.f, e3gVar.h);
                        break;
                    }
                } else {
                    e3gVar.finishFragment();
                    break;
                }
                break;
            case 3:
                e3gVar.k0 = (String) obj;
                e3gVar.l0 = ((Boolean) obj2).booleanValue();
                e3gVar.T.setText(e3gVar.k0);
                e3gVar.T.setVisibility(TextUtils.isEmpty(e3gVar.k0) ? 8 : 0);
                e3gVar.M0();
                break;
            default:
                e3gVar.k0 = (String) obj;
                e3gVar.l0 = ((Boolean) obj2).booleanValue();
                e3gVar.T.setText(e3gVar.k0);
                e3gVar.T.setVisibility(TextUtils.isEmpty(e3gVar.k0) ? 8 : 0);
                e3gVar.M0();
                break;
        }
    }
}
