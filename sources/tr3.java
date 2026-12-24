// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class tr3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xr3) obj).handleMessage(message);
                return true;
            case 1:
                jf6 jf6Var = (jf6) obj;
                hf6 hf6Var = jf6Var.c;
                hf6Var.getClass();
                Iterator it = jf6Var.d.iterator();
                while (it.hasNext()) {
                    if6 if6Var = (if6) it.next();
                    if (!if6Var.d && if6Var.c) {
                        go4 f = if6Var.b.f();
                        if6Var.b = new t41();
                        if6Var.c = false;
                        hf6Var.c(if6Var.a, f);
                    }
                    ktb ktbVar = jf6Var.b;
                    ktbVar.getClass();
                    if (ktbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                za0 za0Var = (za0) obj;
                int i = message.what;
                if (i == 1) {
                    ((aqb) za0Var.g).a();
                } else if (i == 2) {
                    ((bqb) za0Var.h).a();
                } else if (i == 3) {
                    ((cqb) za0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((dqb) za0Var.j).a();
                }
                return true;
        }
    }
}
