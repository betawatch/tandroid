// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q75 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a85 b;

    public /* synthetic */ q75(a85 a85Var, byte b) {
        this.a = b;
        this.b = a85Var;
    }

    @Override // ege
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        a85 a85Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                a85Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = a85Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                ltc ltcVar = new ltc();
                ltcVar.birthday = tL_birthday2;
                TLRPC.UserFull c2 = wp7.w1(a85Var.a).c2(aee.h(a85Var.a).e());
                if (c2 != null) {
                    tL_birthday = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(a85Var.a).sendRequest(ltcVar, new aq0((Object) a85Var, (Object) c2, (Object) tL_birthday, (byte) 27), 1024);
                wp7.w1(a85Var.a).n2();
                wp7.w1(a85Var.a).C4(0L, "BIRTHDAY_SETUP");
                q28.f(a85Var.a).k(q28.u1, new Object[0]);
                a85Var.h2.O(true);
                break;
        }
    }
}
