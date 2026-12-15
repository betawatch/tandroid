// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t78 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ t78(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = fi6.M0(2131747271, null);
                zhc zhcVar = new zhc(2);
                zhcVar.m = M0;
                zhcVar.k = R.raw.passkey;
                arrayList.add(zhcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    zb7 zb7Var = new zb7(passkeysActivity, (byte) 10);
                    int i2 = v78.b;
                    zhc M = zhc.M(v78.class);
                    M.H = passkey;
                    M.E = zb7Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    zhc c = zhc.c(-1, R.drawable.menu_passkey_add, fi6.M0(2131747292, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(zhc.E(bm.G2(bm.Q2(fi6.M0(2131747277, null), -1, 0, new e38(passkeysActivity, (byte) 5), null), true)));
                break;
            default:
                passkeysActivity.c0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
