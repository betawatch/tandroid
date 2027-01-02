// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u28 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ u28(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = md6.M0(2131747161, null);
                zef zefVar = new zef(2);
                zefVar.m = M0;
                zefVar.k = R.raw.passkey;
                arrayList.add(zefVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    qlc qlcVar = (qlc) arrayList2.get(i);
                    gl6 gl6Var = new gl6(passkeysActivity, (byte) 13);
                    int i2 = v28.b;
                    zef M = zef.M(v28.class);
                    M.H = qlcVar;
                    M.E = gl6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.M.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    zef c = zef.c(-1, R.drawable.menu_passkey_add, md6.M0(2131747182, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(zef.E(pm.I2(pm.S2(md6.M0(2131747167, null), -1, 0, new xp7(passkeysActivity, (byte) 13), null), true)));
                break;
            default:
                passkeysActivity.h0((qlc) obj, (String) obj2);
                break;
        }
    }
}
