// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz4 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz4 b;

    public /* synthetic */ fz4(pz4 pz4Var, byte b) {
        this.a = b;
        this.b = pz4Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        pz4 pz4Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                pz4Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = pz4Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = fg7.s1(pz4Var.a).Y1(dgc.h(pz4Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(pz4Var.a).sendRequest(updatebirthday, new qn0((Object) pz4Var, (Object) Y1, (Object) tL_birthday, (byte) 27), 1024);
                fg7.s1(pz4Var.a).j2();
                fg7.s1(pz4Var.a).v4(0L, "BIRTHDAY_SETUP");
                or7.f(pz4Var.a).k(or7.s1, new Object[0]);
                pz4Var.e2.O(true);
                break;
        }
    }
}
