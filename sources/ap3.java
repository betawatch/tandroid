// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ap3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ap3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ep3) obj).handleMessage(message);
                return true;
            case 1:
                h96 h96Var = (h96) obj;
                f96 f96Var = h96Var.c;
                f96Var.getClass();
                Iterator it = h96Var.d.iterator();
                while (it.hasNext()) {
                    g96 g96Var = (g96) it.next();
                    if (!g96Var.d && g96Var.c) {
                        hl4 f = g96Var.b.f();
                        g96Var.b = new o31();
                        g96Var.c = false;
                        f96Var.b(g96Var.a, f);
                    }
                    njb njbVar = h96Var.b;
                    njbVar.getClass();
                    if (njbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                q90 q90Var = (q90) obj;
                int i = message.what;
                if (i == 1) {
                    ((lgb) q90Var.g).a();
                } else if (i == 2) {
                    ((mgb) q90Var.h).a();
                } else if (i == 3) {
                    ((ngb) q90Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((ogb) q90Var.j).a();
                }
                return true;
        }
    }
}
