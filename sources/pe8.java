// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe8 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ pe8(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = on6.M0(2131747235, null);
                zqc zqcVar = new zqc(2);
                zqcVar.m = M0;
                zqcVar.k = R.raw.passkey;
                arrayList.add(zqcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    k67 k67Var = new k67(passkeysActivity, (byte) 11);
                    int i2 = qe8.b;
                    zqc M = zqc.M(qe8.class);
                    M.H = passkey;
                    M.E = k67Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().q4.I.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    zqc c = zqc.c(-1, R.drawable.menu_passkey_add, on6.M0(2131747256, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(zqc.E(cm.G2(cm.Q2(on6.M0(2131747241, null), -1, 0, new p88(passkeysActivity, (byte) 7), null), true)));
                break;
            default:
                passkeysActivity.i0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
