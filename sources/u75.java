// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBirthday;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class u75 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e85 b;

    public /* synthetic */ u75(e85 e85Var, byte b) {
        this.a = b;
        this.b = e85Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        e85 e85Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                e85Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = e85Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
                TLRPC.UserFull c2 = cq7.w1(e85Var.a).c2(yuc.h(e85Var.a).e());
                if (c2 != null) {
                    tL_birthday = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(e85Var.a).sendRequest(tLMethod_account_updateBirthday, new dq0((Object) e85Var, (Object) c2, (Object) tL_birthday, (byte) 27), 1024);
                cq7.w1(e85Var.a).n2();
                cq7.w1(e85Var.a).B4(0L, "BIRTHDAY_SETUP");
                v28.f(e85Var.a).k(v28.u1, new Object[0]);
                e85Var.h2.O(true);
                break;
        }
    }
}
