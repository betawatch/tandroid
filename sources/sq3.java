// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                nc6 nc6Var = (nc6) obj;
                lc6 lc6Var = nc6Var.c;
                lc6Var.getClass();
                Iterator it = nc6Var.d.iterator();
                while (it.hasNext()) {
                    mc6 mc6Var = (mc6) it.next();
                    if (!mc6Var.d && mc6Var.c) {
                        nn4 f = mc6Var.b.f();
                        mc6Var.b = new m41();
                        mc6Var.c = false;
                        lc6Var.e(mc6Var.a, f);
                    }
                    gob gobVar = nc6Var.b;
                    gobVar.getClass();
                    if (gobVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                oa0 oa0Var = (oa0) obj;
                int i = message.what;
                if (i == 1) {
                    ((elb) oa0Var.g).a();
                } else if (i == 2) {
                    ((flb) oa0Var.h).a();
                } else if (i == 3) {
                    ((glb) oa0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((hlb) oa0Var.j).a();
                }
                return true;
        }
    }
}
