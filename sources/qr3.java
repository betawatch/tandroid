// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class qr3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ur3) obj).handleMessage(message);
                return true;
            case 1:
                xe6 xe6Var = (xe6) obj;
                ve6 ve6Var = xe6Var.c;
                ve6Var.getClass();
                Iterator it = xe6Var.d.iterator();
                while (it.hasNext()) {
                    we6 we6Var = (we6) it.next();
                    if (!we6Var.d && we6Var.c) {
                        io4 f = we6Var.b.f();
                        we6Var.b = new w41();
                        we6Var.c = false;
                        ve6Var.e(we6Var.a, f);
                    }
                    erb erbVar = xe6Var.b;
                    erbVar.getClass();
                    if (erbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                za0 za0Var = (za0) obj;
                int i = message.what;
                if (i == 1) {
                    ((bob) za0Var.g).a();
                } else if (i == 2) {
                    ((cob) za0Var.h).a();
                } else if (i == 3) {
                    ((dob) za0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((eob) za0Var.j).a();
                }
                return true;
        }
    }
}
