// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class rq3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vq3) obj).handleMessage(message);
                return true;
            case 1:
                bc6 bc6Var = (bc6) obj;
                zb6 zb6Var = bc6Var.c;
                zb6Var.getClass();
                Iterator it = bc6Var.d.iterator();
                while (it.hasNext()) {
                    ac6 ac6Var = (ac6) it.next();
                    if (!ac6Var.d && ac6Var.c) {
                        cn4 f = ac6Var.b.f();
                        ac6Var.b = new l41();
                        ac6Var.c = false;
                        zb6Var.b(ac6Var.a, f);
                    }
                    smb smbVar = bc6Var.b;
                    smbVar.getClass();
                    if (smbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                na0 na0Var = (na0) obj;
                int i = message.what;
                if (i == 1) {
                    ((qjb) na0Var.g).a();
                } else if (i == 2) {
                    ((rjb) na0Var.h).a();
                } else if (i == 3) {
                    ((sjb) na0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((tjb) na0Var.j).a();
                }
                return true;
        }
    }
}
