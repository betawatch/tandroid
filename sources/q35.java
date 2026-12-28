// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q35 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z35 b;

    public /* synthetic */ q35(z35 z35Var, byte b) {
        this.a = b;
        this.b = z35Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        gqb gqbVar;
        byte b = this.a;
        z35 z35Var = this.b;
        switch (b) {
            case 0:
                gqb gqbVar2 = (gqb) obj;
                ymd ymdVar = new ymd();
                ymdVar.birthday = gqbVar2;
                rzc c2 = gj7.w1(z35Var.a).c2(b6f.h(z35Var.a).e());
                if (c2 != null) {
                    gqbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = gqbVar2;
                } else {
                    gqbVar = null;
                }
                ConnectionsManager.getInstance(z35Var.a).sendRequest(ymdVar, new dp0((Object) z35Var, (Object) c2, (Object) gqbVar, (byte) 27), 1024);
                gj7.w1(z35Var.a).n2();
                gj7.w1(z35Var.a).C4(0L, "BIRTHDAY_SETUP");
                yv7.f(z35Var.a).k(yv7.u1, new Object[0]);
                z35Var.h2.O(true);
                break;
            case 1:
                ArrayList arrayList = z35Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                ((Boolean) obj).getClass();
                z35Var.dismiss();
                break;
        }
    }
}
