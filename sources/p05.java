// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class p05 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z05 b;

    public /* synthetic */ p05(z05 z05Var, byte b) {
        this.a = b;
        this.b = z05Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        z05 z05Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                z05Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = z05Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = qh7.s1(z05Var.a).Y1(uic.h(z05Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(z05Var.a).sendRequest(updatebirthday, new io0((Object) z05Var, (Object) Y1, (Object) tL_birthday, (byte) 27), 1024);
                qh7.s1(z05Var.a).j2();
                qh7.s1(z05Var.a).w4(0L, "BIRTHDAY_SETUP");
                yt7.f(z05Var.a).k(yt7.u1, new Object[0]);
                z05Var.e2.O(true);
                break;
        }
    }
}
