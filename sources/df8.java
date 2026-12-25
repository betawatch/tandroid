// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class df8 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ df8(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = uo6.M0(2131747194, null);
                yrc yrcVar = new yrc(2);
                yrcVar.m = M0;
                yrcVar.k = R.raw.passkey;
                arrayList.add(yrcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    tw6 tw6Var = new tw6(passkeysActivity, (byte) 13);
                    int i2 = ef8.b;
                    yrc M = yrc.M(ef8.class);
                    M.H = passkey;
                    M.E = tw6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.M.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    yrc c = yrc.c(-1, R.drawable.menu_passkey_add, uo6.M0(2131747215, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(yrc.E(cn.H2(cn.R2(uo6.M0(2131747200, null), -1, 0, new p18(passkeysActivity, (byte) 15), null), true)));
                break;
            default:
                passkeysActivity.i0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
