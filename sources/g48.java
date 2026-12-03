// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g48 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ g48(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = of6.M0(2131747343, null);
                bec becVar = new bec(2);
                becVar.m = M0;
                becVar.k = R.raw.passkey;
                arrayList.add(becVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    nv7 nv7Var = new nv7(passkeysActivity, (byte) 6);
                    int i2 = i48.b;
                    bec L = bec.L(i48.class);
                    L.H = passkey;
                    L.E = nv7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().l4.G.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    bec c = bec.c(-1, R.drawable.menu_passkey_add, of6.M0(2131747364, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(bec.D(ol.E2(ol.O2(of6.M0(2131747349, null), -1, 0, new nf7(passkeysActivity, (byte) 26), null), true)));
                break;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
