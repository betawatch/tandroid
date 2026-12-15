// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class pr3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((tr3) obj).handleMessage(message);
                return true;
            case 1:
                ue6 ue6Var = (ue6) obj;
                se6 se6Var = ue6Var.c;
                se6Var.getClass();
                Iterator it = ue6Var.d.iterator();
                while (it.hasNext()) {
                    te6 te6Var = (te6) it.next();
                    if (!te6Var.d && te6Var.c) {
                        ho4 f = te6Var.b.f();
                        te6Var.b = new w41();
                        te6Var.c = false;
                        se6Var.e(te6Var.a, f);
                    }
                    yqb yqbVar = ue6Var.b;
                    yqbVar.getClass();
                    if (yqbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                za0 za0Var = (za0) obj;
                int i = message.what;
                if (i == 1) {
                    ((wnb) za0Var.g).a();
                } else if (i == 2) {
                    ((xnb) za0Var.h).a();
                } else if (i == 3) {
                    ((ynb) za0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((znb) za0Var.j).a();
                }
                return true;
        }
    }
}
