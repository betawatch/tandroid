// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h25 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r25 b;

    public /* synthetic */ h25(r25 r25Var, byte b) {
        this.a = b;
        this.b = r25Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        r25 r25Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                r25Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = r25Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = ij7.s1(r25Var.a).Y1(wkc.h(r25Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(r25Var.a).sendRequest(updatebirthday, new oo0((Object) r25Var, (Object) Y1, (Object) tL_birthday, (byte) 27), 1024);
                ij7.s1(r25Var.a).j2();
                ij7.s1(r25Var.a).w4(0L, "BIRTHDAY_SETUP");
                ov7.f(r25Var.a).k(ov7.u1, new Object[0]);
                r25Var.e2.O(true);
                break;
        }
    }
}
