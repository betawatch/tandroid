// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k39 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m39 b;

    public /* synthetic */ k39(m39 m39Var, byte b) {
        this.a = b;
        this.b = m39Var;
    }

    @Override // ege
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        int i;
        int i2;
        byte b = this.a;
        m39 m39Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = m39Var.d;
                privacyControlActivity.Q = ((Integer) obj).intValue();
                an.Z3(privacyControlActivity.o0, privacyControlActivity.c);
                privacyControlActivity.W0();
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                ltc ltcVar = new ltc();
                ltcVar.birthday = tL_birthday2;
                PrivacyControlActivity privacyControlActivity2 = m39Var.d;
                TLRPC.UserFull c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e());
                if (c2 != null) {
                    tL_birthday = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = tL_birthday2;
                    privacyControlActivity2.getMessagesStorage().q2(c2, false);
                } else {
                    tL_birthday = null;
                }
                privacyControlActivity2.getMessagesController().n2();
                privacyControlActivity2.getConnectionsManager().sendRequest(ltcVar, new l39(m39Var, c2, tL_birthday, (byte) 0), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                wp7.w1(i).C4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                q28.f(i2).k(q28.p5, new Object[0]);
                privacyControlActivity2.Y0(true);
                break;
        }
    }
}
