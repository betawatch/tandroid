// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev8 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv8 b;

    public /* synthetic */ ev8(gv8 gv8Var, byte b) {
        this.a = b;
        this.b = gv8Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        int i;
        int i2;
        byte b = this.a;
        gv8 gv8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = gv8Var.d;
                privacyControlActivity.N = ((Integer) obj).intValue();
                am.X3(privacyControlActivity.l0, privacyControlActivity.c);
                privacyControlActivity.P0();
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                PrivacyControlActivity privacyControlActivity2 = gv8Var.d;
                TLRPC.UserFull Y1 = privacyControlActivity2.getMessagesController().Y1(privacyControlActivity2.getUserConfig().e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    privacyControlActivity2.getMessagesStorage().m2(Y1, false);
                } else {
                    tL_birthday = null;
                }
                privacyControlActivity2.getMessagesController().j2();
                privacyControlActivity2.getConnectionsManager().sendRequest(updatebirthday, new fv8(gv8Var, Y1, tL_birthday, (byte) 0), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                li7.s1(i).w4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                ru7.f(i2).k(ru7.l5, new Object[0]);
                privacyControlActivity2.R0(true);
                break;
        }
    }
}
