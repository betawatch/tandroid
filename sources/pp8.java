// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp8 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qp8 b;

    public /* synthetic */ pp8(qp8 qp8Var, byte b) {
        this.a = b;
        this.b = qp8Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        wfb wfbVar;
        int i;
        int i2;
        byte b = this.a;
        qp8 qp8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = qp8Var.d;
                privacyControlActivity.Q = ((Integer) obj).intValue();
                pm.Z3(privacyControlActivity.o0, privacyControlActivity.c);
                privacyControlActivity.W0();
                break;
            default:
                wfb wfbVar2 = (wfb) obj;
                azd azdVar = new azd();
                azdVar.birthday = wfbVar2;
                PrivacyControlActivity privacyControlActivity2 = qp8Var.d;
                x8d c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e());
                if (c2 != null) {
                    wfbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = wfbVar2;
                    privacyControlActivity2.getMessagesStorage().r2(c2, false);
                } else {
                    wfbVar = null;
                }
                privacyControlActivity2.getMessagesController().n2();
                privacyControlActivity2.getConnectionsManager().sendRequest(azdVar, new k58(qp8Var, c2, wfbVar, (byte) 3), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                rd7.w1(i).A4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                jq7.f(i2).k(jq7.p5, new Object[0]);
                privacyControlActivity2.Y0(true);
                break;
        }
    }
}
