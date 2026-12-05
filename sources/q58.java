// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q58 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ q58(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = ag6.M0(2131747303, null);
                rfc rfcVar = new rfc(2);
                rfcVar.m = M0;
                rfcVar.k = R.raw.passkey;
                arrayList.add(rfcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    is7 is7Var = new is7(passkeysActivity, (byte) 7);
                    int i2 = t58.b;
                    rfc L = rfc.L(t58.class);
                    L.H = passkey;
                    L.E = is7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    rfc c = rfc.c(-1, R.drawable.menu_passkey_add, ag6.M0(2131747324, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(rfc.D(pl.F2(pl.P2(ag6.M0(2131747309, null), -1, 0, new s58(passkeysActivity, (byte) 0), null), true)));
                break;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
