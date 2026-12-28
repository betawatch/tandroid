// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d88 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ d88(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = ki6.M0(2131747194, null);
                d3f d3fVar = new d3f(2);
                d3fVar.m = M0;
                d3fVar.k = R.raw.passkey;
                arrayList.add(d3fVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    uhc uhcVar = (uhc) arrayList2.get(i);
                    hq6 hq6Var = new hq6(passkeysActivity, (byte) 13);
                    int i2 = e88.b;
                    d3f M = d3f.M(e88.class);
                    M.H = uhcVar;
                    M.E = hq6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.L.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    d3f c = d3f.c(-1, R.drawable.menu_passkey_add, ki6.M0(2131747215, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(d3f.E(nm.I2(nm.S2(ki6.M0(2131747200, null), -1, 0, new su7(passkeysActivity, (byte) 15), null), true)));
                break;
            default:
                passkeysActivity.j0((uhc) obj, (String) obj2);
                break;
        }
    }
}
