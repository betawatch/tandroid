// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t68 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ t68(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = jh6.M0(2131747287, null);
                ggc ggcVar = new ggc(2);
                ggcVar.m = M0;
                ggcVar.k = R.raw.passkey;
                arrayList.add(ggcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    fb7 fb7Var = new fb7(passkeysActivity, (byte) 10);
                    int i2 = u68.b;
                    ggc L = ggc.L(u68.class);
                    L.H = passkey;
                    L.E = fb7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    ggc c = ggc.c(-1, R.drawable.menu_passkey_add, jh6.M0(2131747308, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(ggc.D(am.G2(am.Q2(jh6.M0(2131747293, null), -1, 0, new w48(passkeysActivity, (byte) 3), null), true)));
                break;
            default:
                passkeysActivity.c0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
