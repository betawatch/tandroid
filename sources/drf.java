// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class drf implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nrf b;

    public /* synthetic */ drf(nrf nrfVar, byte b) {
        this.a = b;
        this.b = nrfVar;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nrf nrfVar = this.b;
        switch (b) {
            case 0:
                nrfVar.y0((d2d) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    nrfVar.i0 = wallettransaction.fee;
                    nrfVar.L0();
                    break;
                }
                break;
            case 2:
                d2d d2dVar = (d2d) obj;
                nrfVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    nrfVar.e = d2dVar;
                    if (d2dVar != null) {
                        nrfVar.h = d2dVar.address;
                    }
                    xa xaVar = nrfVar.a;
                    if (xaVar != null) {
                        xaVar.j3.O(true);
                    }
                    nrfVar.K0();
                    nrfVar.A0();
                    wqf wqfVar = nrfVar.w;
                    if (wqfVar != null) {
                        wqfVar.a(nrfVar.f, nrfVar.h);
                        break;
                    }
                } else {
                    nrfVar.finishFragment();
                    break;
                }
                break;
            case 3:
                nrfVar.k0 = (String) obj;
                nrfVar.l0 = ((Boolean) obj2).booleanValue();
                nrfVar.T.setText(nrfVar.k0);
                nrfVar.T.setVisibility(TextUtils.isEmpty(nrfVar.k0) ? 8 : 0);
                nrfVar.M0();
                break;
            default:
                nrfVar.k0 = (String) obj;
                nrfVar.l0 = ((Boolean) obj2).booleanValue();
                nrfVar.T.setText(nrfVar.k0);
                nrfVar.T.setVisibility(TextUtils.isEmpty(nrfVar.k0) ? 8 : 0);
                nrfVar.M0();
                break;
        }
    }
}
