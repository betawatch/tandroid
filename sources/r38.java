// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r38 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ r38(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = ue6.M0(2131747346, null);
                hdc hdcVar = new hdc(2);
                hdcVar.m = M0;
                hdcVar.k = R.raw.passkey;
                arrayList.add(hdcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    yu7 yu7Var = new yu7(passkeysActivity, (byte) 6);
                    int i2 = t38.b;
                    hdc L = hdc.L(t38.class);
                    L.H = passkey;
                    L.E = yu7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().l4.F.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    hdc c = hdc.c(-1, R.drawable.menu_passkey_add, ue6.M0(2131747367, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(hdc.D(gl.E2(gl.O2(ue6.M0(2131747352, null), -1, 0, new ja7(passkeysActivity, (byte) 27), null), true)));
                break;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
