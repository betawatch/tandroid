// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx8 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx8 b;

    public /* synthetic */ rx8(sx8 sx8Var, byte b) {
        this.a = b;
        this.b = sx8Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        osb osbVar;
        int i;
        int i2;
        byte b = this.a;
        sx8 sx8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = sx8Var.d;
                privacyControlActivity.Q = ((Integer) obj).intValue();
                nm.Z3(privacyControlActivity.o0, privacyControlActivity.c);
                privacyControlActivity.W0();
                break;
            default:
                osb osbVar2 = (osb) obj;
                tpd tpdVar = new tpd();
                tpdVar.birthday = osbVar2;
                PrivacyControlActivity privacyControlActivity2 = sx8Var.d;
                l2d c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e());
                if (c2 != null) {
                    osbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = osbVar2;
                    privacyControlActivity2.getMessagesStorage().r2(c2, false);
                } else {
                    osbVar = null;
                }
                privacyControlActivity2.getMessagesController().n2();
                privacyControlActivity2.getConnectionsManager().sendRequest(tpdVar, new pc8(sx8Var, c2, osbVar, (byte) 3), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                mk7.w1(i).A4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                ex7.f(i2).k(ex7.p5, new Object[0]);
                privacyControlActivity2.Y0(true);
                break;
        }
    }
}
