// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n28 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ n28(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = xd6.M0(2131747348, null);
                acc accVar = new acc(2);
                accVar.m = M0;
                accVar.k = R.raw.passkey;
                arrayList.add(accVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    tt7 tt7Var = new tt7(passkeysActivity, (byte) 6);
                    int i2 = p28.b;
                    acc K = acc.K(p28.class);
                    K.H = passkey;
                    K.E = tt7Var;
                    arrayList.add(K);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().l4.F.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    acc c = acc.c(-1, R.drawable.menu_passkey_add, xd6.M0(2131747369, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(acc.C(hl.E2(hl.O2(xd6.M0(2131747354, null), -1, 0, new qg7(passkeysActivity, (byte) 23), null), true)));
                break;
            default:
                passkeysActivity.a0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
