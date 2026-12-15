// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                ve6 ve6Var = (ve6) obj;
                te6 te6Var = ve6Var.c;
                te6Var.getClass();
                Iterator it = ve6Var.d.iterator();
                while (it.hasNext()) {
                    ue6 ue6Var = (ue6) it.next();
                    if (!ue6Var.d && ue6Var.c) {
                        io4 f = ue6Var.b.f();
                        ue6Var.b = new w41();
                        ue6Var.c = false;
                        te6Var.e(ue6Var.a, f);
                    }
                    crb crbVar = ve6Var.b;
                    crbVar.getClass();
                    if (crbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                za0 za0Var = (za0) obj;
                int i = message.what;
                if (i == 1) {
                    ((znb) za0Var.g).a();
                } else if (i == 2) {
                    ((aob) za0Var.h).a();
                } else if (i == 3) {
                    ((bob) za0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((cob) za0Var.j).a();
                }
                return true;
        }
    }
}
