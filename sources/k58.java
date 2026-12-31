// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k58 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ k58(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = rf6.M0(2131747161, null);
                aff affVar = new aff(2);
                affVar.m = M0;
                affVar.k = R.raw.passkey;
                arrayList.add(affVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    tmc tmcVar = (tmc) arrayList2.get(i);
                    ln6 ln6Var = new ln6(passkeysActivity, (byte) 13);
                    int i2 = l58.b;
                    aff M = aff.M(l58.class);
                    M.H = tmcVar;
                    M.E = ln6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.M.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    aff c = aff.c(-1, R.drawable.menu_passkey_add, rf6.M0(2131747182, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(aff.E(pm.I2(pm.S2(rf6.M0(2131747167, null), -1, 0, new sr7(passkeysActivity, (byte) 14), null), true)));
                break;
            default:
                passkeysActivity.i0((tmc) obj, (String) obj2);
                break;
        }
    }
}
