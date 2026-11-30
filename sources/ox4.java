// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox4 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx4 b;

    public /* synthetic */ ox4(yx4 yx4Var, byte b) {
        this.a = b;
        this.b = yx4Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        yx4 yx4Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                yx4Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = yx4Var.h2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = ce7.s1(yx4Var.a).Y1(pdc.h(yx4Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(yx4Var.a).sendRequest(updatebirthday, new fn0((Object) yx4Var, (Object) Y1, (Object) tL_birthday, (byte) 27), 1024);
                ce7.s1(yx4Var.a).j2();
                ce7.s1(yx4Var.a).v4(0L, "BIRTHDAY_SETUP");
                ep7.f(yx4Var.a).k(ep7.s1, new Object[0]);
                yx4Var.i2.O(true);
                break;
        }
    }
}
