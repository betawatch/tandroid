// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e78 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ e78(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = kh6.M0(2131747295, null);
                sgc sgcVar = new sgc(2);
                sgcVar.m = M0;
                sgcVar.k = R.raw.passkey;
                arrayList.add(sgcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    sc7 sc7Var = new sc7(passkeysActivity, (byte) 9);
                    int i2 = f78.b;
                    sgc L = sgc.L(f78.class);
                    L.H = passkey;
                    L.E = sc7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    sgc c = sgc.c(-1, R.drawable.menu_passkey_add, kh6.M0(2131747316, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(sgc.D(bm.G2(bm.Q2(kh6.M0(2131747301, null), -1, 0, new o28(passkeysActivity, (byte) 5), null), true)));
                break;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
