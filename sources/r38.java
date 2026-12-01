// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r38 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ r38(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = ve6.M0(2131747348, null);
                fdc fdcVar = new fdc(2);
                fdcVar.m = M0;
                fdcVar.k = R.raw.passkey;
                arrayList.add(fdcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    xu7 xu7Var = new xu7(passkeysActivity, (byte) 6);
                    int i2 = s38.b;
                    fdc L = fdc.L(s38.class);
                    L.H = passkey;
                    L.E = xu7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().l4.F.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    fdc c = fdc.c(-1, R.drawable.menu_passkey_add, ve6.M0(2131747369, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(fdc.D(gl.E2(gl.O2(ve6.M0(2131747354, null), -1, 0, new gg7(passkeysActivity, (byte) 24), null), true)));
                break;
            default:
                passkeysActivity.a0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
