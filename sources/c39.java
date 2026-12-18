// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c39 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d39 b;

    public /* synthetic */ c39(d39 d39Var, byte b) {
        this.a = b;
        this.b = d39Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        int i;
        int i2;
        byte b = this.a;
        d39 d39Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = d39Var.d;
                privacyControlActivity.Q = ((Integer) obj).intValue();
                cm.X3(privacyControlActivity.o0, privacyControlActivity.c);
                privacyControlActivity.W0();
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                PrivacyControlActivity privacyControlActivity2 = d39Var.d;
                TLRPC.UserFull Y1 = privacyControlActivity2.getMessagesController().Y1(privacyControlActivity2.getUserConfig().e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    privacyControlActivity2.getMessagesStorage().p2(Y1, false);
                } else {
                    tL_birthday = null;
                }
                privacyControlActivity2.getMessagesController().j2();
                privacyControlActivity2.getConnectionsManager().sendRequest(updatebirthday, new nh8(d39Var, Y1, tL_birthday, (byte) 3), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                ep7.s1(i).w4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                v18.f(i2).k(v18.l5, new Object[0]);
                privacyControlActivity2.Y0(true);
                break;
        }
    }
}
