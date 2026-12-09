// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t15 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d25 b;

    public /* synthetic */ t15(d25 d25Var, byte b) {
        this.a = b;
        this.b = d25Var;
    }

    @Override // glc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        d25 d25Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                d25Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = d25Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = xi7.s1(d25Var.a).Y1(njc.h(d25Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(d25Var.a).sendRequest(updatebirthday, new no0((Object) d25Var, (Object) Y1, (Object) tL_birthday, (byte) 27), 1024);
                xi7.s1(d25Var.a).j2();
                xi7.s1(d25Var.a).w4(0L, "BIRTHDAY_SETUP");
                dv7.f(d25Var.a).k(dv7.u1, new Object[0]);
                d25Var.e2.O(true);
                break;
        }
    }
}
