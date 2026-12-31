// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a15 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i15 b;

    public /* synthetic */ a15(i15 i15Var, byte b) {
        this.a = b;
        this.b = i15Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        elb elbVar;
        byte b = this.a;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                elb elbVar2 = (elb) obj;
                vyd vydVar = new vyd();
                vydVar.birthday = elbVar2;
                t8d c2 = gg7.w1(i15Var.a).c2(zhf.h(i15Var.a).e());
                if (c2 != null) {
                    elbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = elbVar2;
                } else {
                    elbVar = null;
                }
                ConnectionsManager.getInstance(i15Var.a).sendRequest(vydVar, new wo0((Object) i15Var, (Object) c2, (Object) elbVar, (byte) 27), 1024);
                gg7.w1(i15Var.a).n2();
                gg7.w1(i15Var.a).A4(0L, "BIRTHDAY_SETUP");
                ws7.f(i15Var.a).k(ws7.u1, new Object[0]);
                i15Var.h2.O(true);
                break;
            case 1:
                ArrayList arrayList = i15Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                i15Var.dismiss();
                break;
        }
    }
}
