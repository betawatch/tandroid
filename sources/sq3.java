// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class sq3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wq3) obj).handleMessage(message);
                return true;
            case 1:
                dc6 dc6Var = (dc6) obj;
                bc6 bc6Var = dc6Var.c;
                bc6Var.getClass();
                Iterator it = dc6Var.d.iterator();
                while (it.hasNext()) {
                    cc6 cc6Var = (cc6) it.next();
                    if (!cc6Var.d && cc6Var.c) {
                        dn4 f = cc6Var.b.f();
                        cc6Var.b = new m41();
                        cc6Var.c = false;
                        bc6Var.b(cc6Var.a, f);
                    }
                    tmb tmbVar = dc6Var.b;
                    tmbVar.getClass();
                    if (tmbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                oa0 oa0Var = (oa0) obj;
                int i = message.what;
                if (i == 1) {
                    ((rjb) oa0Var.g).a();
                } else if (i == 2) {
                    ((sjb) oa0Var.h).a();
                } else if (i == 3) {
                    ((tjb) oa0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((ujb) oa0Var.j).a();
                }
                return true;
        }
    }
}
