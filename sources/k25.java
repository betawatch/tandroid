// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k25 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u25 b;

    public /* synthetic */ k25(u25 u25Var, byte b) {
        this.a = b;
        this.b = u25Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        u25 u25Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                u25Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = u25Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = mj7.s1(u25Var.a).Y1(glc.h(u25Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(u25Var.a).sendRequest(updatebirthday, new oo0((Object) u25Var, (Object) Y1, (Object) tL_birthday, (byte) 27), 1024);
                mj7.s1(u25Var.a).j2();
                mj7.s1(u25Var.a).w4(0L, "BIRTHDAY_SETUP");
                sv7.f(u25Var.a).k(sv7.u1, new Object[0]);
                u25Var.e2.O(true);
                break;
        }
    }
}
