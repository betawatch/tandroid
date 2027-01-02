// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class r2g implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b3g b;

    public /* synthetic */ r2g(b3g b3gVar, byte b) {
        this.a = b;
        this.b = b3gVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        b3g b3gVar = this.b;
        switch (b) {
            case 0:
                b3gVar.y0((qcd) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    b3gVar.i0 = wallettransaction.fee;
                    b3gVar.L0();
                    break;
                }
                break;
            case 2:
                qcd qcdVar = (qcd) obj;
                b3gVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    b3gVar.e = qcdVar;
                    if (qcdVar != null) {
                        b3gVar.h = qcdVar.address;
                    }
                    za zaVar = b3gVar.a;
                    if (zaVar != null) {
                        zaVar.j3.O(true);
                    }
                    b3gVar.K0();
                    b3gVar.A0();
                    k2g k2gVar = b3gVar.w;
                    if (k2gVar != null) {
                        k2gVar.a(b3gVar.f, b3gVar.h);
                        break;
                    }
                } else {
                    b3gVar.finishFragment();
                    break;
                }
                break;
            case 3:
                b3gVar.k0 = (String) obj;
                b3gVar.l0 = ((Boolean) obj2).booleanValue();
                b3gVar.T.setText(b3gVar.k0);
                b3gVar.T.setVisibility(TextUtils.isEmpty(b3gVar.k0) ? 8 : 0);
                b3gVar.M0();
                break;
            default:
                b3gVar.k0 = (String) obj;
                b3gVar.l0 = ((Boolean) obj2).booleanValue();
                b3gVar.T.setText(b3gVar.k0);
                b3gVar.T.setVisibility(TextUtils.isEmpty(b3gVar.k0) ? 8 : 0);
                b3gVar.M0();
                break;
        }
    }
}
