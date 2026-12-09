// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ar3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ar3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((er3) obj).handleMessage(message);
                return true;
            case 1:
                xd6 xd6Var = (xd6) obj;
                vd6 vd6Var = xd6Var.c;
                vd6Var.getClass();
                Iterator it = xd6Var.d.iterator();
                while (it.hasNext()) {
                    wd6 wd6Var = (wd6) it.next();
                    if (!wd6Var.d && wd6Var.c) {
                        tn4 g = wd6Var.b.g();
                        wd6Var.b = new w41();
                        wd6Var.c = false;
                        vd6Var.f(wd6Var.a, g);
                    }
                    kpb kpbVar = xd6Var.b;
                    kpbVar.getClass();
                    if (kpbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                ya0 ya0Var = (ya0) obj;
                int i = message.what;
                if (i == 1) {
                    ((imb) ya0Var.g).a();
                } else if (i == 2) {
                    ((jmb) ya0Var.h).a();
                } else if (i == 3) {
                    ((kmb) ya0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((lmb) ya0Var.j).a();
                }
                return true;
        }
    }
}
