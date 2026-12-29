// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class r35 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a45 b;

    public /* synthetic */ r35(a45 a45Var, byte b) {
        this.a = b;
        this.b = a45Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        osb osbVar;
        byte b = this.a;
        a45 a45Var = this.b;
        switch (b) {
            case 0:
                osb osbVar2 = (osb) obj;
                tpd tpdVar = new tpd();
                tpdVar.birthday = osbVar2;
                l2d c2 = mk7.w1(a45Var.a).c2(t9f.h(a45Var.a).e());
                if (c2 != null) {
                    osbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = osbVar2;
                } else {
                    osbVar = null;
                }
                ConnectionsManager.getInstance(a45Var.a).sendRequest(tpdVar, new dp0((Object) a45Var, (Object) c2, (Object) osbVar, (byte) 27), 1024);
                mk7.w1(a45Var.a).n2();
                mk7.w1(a45Var.a).A4(0L, "BIRTHDAY_SETUP");
                ex7.f(a45Var.a).k(ex7.u1, new Object[0]);
                a45Var.h2.O(true);
                break;
            case 1:
                ArrayList arrayList = a45Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                a45Var.dismiss();
                break;
        }
    }
}
