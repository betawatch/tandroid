// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r18 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ r18(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = nd6.M0(2131747324, null);
                ebc ebcVar = new ebc(2);
                ebcVar.m = M0;
                ebcVar.k = R.raw.passkey;
                arrayList.add(ebcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    b97 b97Var = new b97(passkeysActivity, (byte) 8);
                    int i2 = s18.b;
                    ebc K = ebc.K(s18.class);
                    K.H = passkey;
                    K.E = b97Var;
                    arrayList.add(K);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().m4.F.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    ebc c = ebc.c(-1, R.drawable.menu_passkey_add, nd6.M0(2131747345, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(ebc.C(hm.D2(hm.N2(nd6.M0(2131747330, null), -1, 0, new c97(passkeysActivity, (byte) 24), null), true)));
                break;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
