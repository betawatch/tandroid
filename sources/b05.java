// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b05 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l05 b;

    public /* synthetic */ b05(l05 l05Var, byte b) {
        this.a = b;
        this.b = l05Var;
    }

    @Override // qic
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        l05 l05Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                l05Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = l05Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = ah7.s1(l05Var.a).Y1(ygc.h(l05Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(l05Var.a).sendRequest(updatebirthday, new do0((Object) l05Var, (Object) Y1, (Object) tL_birthday, (byte) 27), 1024);
                ah7.s1(l05Var.a).j2();
                ah7.s1(l05Var.a).w4(0L, "BIRTHDAY_SETUP");
                es7.f(l05Var.a).k(es7.s1, new Object[0]);
                l05Var.e2.O(true);
                break;
        }
    }
}
