// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss8 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ts8 b;

    public /* synthetic */ ss8(ts8 ts8Var, byte b) {
        this.a = b;
        this.b = ts8Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        elb elbVar;
        int i;
        int i2;
        byte b = this.a;
        ts8 ts8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = ts8Var.d;
                privacyControlActivity.Q = ((Integer) obj).intValue();
                pm.Z3(privacyControlActivity.o0, privacyControlActivity.c);
                privacyControlActivity.W0();
                break;
            default:
                elb elbVar2 = (elb) obj;
                vyd vydVar = new vyd();
                vydVar.birthday = elbVar2;
                PrivacyControlActivity privacyControlActivity2 = ts8Var.d;
                t8d c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e());
                if (c2 != null) {
                    elbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = elbVar2;
                    privacyControlActivity2.getMessagesStorage().r2(c2, false);
                } else {
                    elbVar = null;
                }
                privacyControlActivity2.getMessagesController().n2();
                privacyControlActivity2.getConnectionsManager().sendRequest(vydVar, new z78(ts8Var, c2, elbVar, (byte) 3), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                gg7.w1(i).A4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                ws7.f(i2).k(ws7.p5, new Object[0]);
                privacyControlActivity2.Y0(true);
                break;
        }
    }
}
