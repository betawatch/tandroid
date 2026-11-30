// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h18 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ h18(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = sc6.M0(2131747348, null);
                tac tacVar = new tac(2);
                tacVar.m = M0;
                tacVar.k = R.raw.passkey;
                arrayList.add(tacVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    ls7 ls7Var = new ls7(passkeysActivity, (byte) 6);
                    int i2 = i18.b;
                    tac K = tac.K(i18.class);
                    K.H = passkey;
                    K.E = ls7Var;
                    arrayList.add(K);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().l4.F.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    tac c = tac.c(-1, R.drawable.menu_passkey_add, sc6.M0(2131747369, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(tac.C(gl.E2(gl.O2(sc6.M0(2131747354, null), -1, 0, new vi7(passkeysActivity, (byte) 22), null), true)));
                break;
            default:
                passkeysActivity.Z((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
