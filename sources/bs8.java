// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bs8 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds8 b;

    public /* synthetic */ bs8(ds8 ds8Var, byte b) {
        this.a = b;
        this.b = ds8Var;
    }

    @Override // shc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        int i;
        int i2;
        byte b = this.a;
        ds8 ds8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = ds8Var.d;
                privacyControlActivity.N = ((Integer) obj).intValue();
                gl.V3(privacyControlActivity.l0, privacyControlActivity.c);
                privacyControlActivity.N0();
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                PrivacyControlActivity privacyControlActivity2 = ds8Var.d;
                TLRPC.UserFull Y1 = privacyControlActivity2.getMessagesController().Y1(privacyControlActivity2.getUserConfig().e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    privacyControlActivity2.getMessagesStorage().l2(Y1, false);
                } else {
                    tL_birthday = null;
                }
                privacyControlActivity2.getMessagesController().j2();
                privacyControlActivity2.getConnectionsManager().sendRequest(updatebirthday, new cs8(ds8Var, Y1, tL_birthday, (byte) 0), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                fg7.s1(i).v4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                nr7.f(i2).k(nr7.j5, new Object[0]);
                privacyControlActivity2.P0(true);
                break;
        }
    }
}
