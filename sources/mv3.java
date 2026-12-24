// default package

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class mv3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qv3) obj).handleMessage(message);
                return true;
            case 1:
                kl6 kl6Var = (kl6) obj;
                il6 il6Var = kl6Var.d;
                il6Var.getClass();
                Iterator it = kl6Var.e.iterator();
                while (it.hasNext()) {
                    jl6 jl6Var = (jl6) it.next();
                    if (!jl6Var.d && jl6Var.c) {
                        ht4 f = jl6Var.b.f();
                        jl6Var.b = new n61();
                        jl6Var.c = false;
                        il6Var.d(jl6Var.a, f);
                    }
                    h1c h1cVar = kl6Var.c;
                    h1cVar.getClass();
                    if (h1cVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                kc0 kc0Var = (kc0) obj;
                int i = message.what;
                if (i == 1) {
                    ((uxb) kc0Var.g).a();
                } else if (i == 2) {
                    ((vxb) kc0Var.h).a();
                } else if (i == 3) {
                    ((wxb) kc0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((xxb) kc0Var.j).a();
                }
                return true;
            default:
                coc cocVar = (coc) obj;
                if (!cocVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 == 1) {
                            ArrayList arrayList = cocVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((wqa) arrayList.get(i3)).start();
                            }
                        } else if (i2 == 2) {
                            cocVar.m.add((xaa) message.obj);
                            if (!cocVar.v) {
                                cocVar.i.j(3);
                                cocVar.v = true;
                            }
                        } else if (i2 == 3) {
                            cocVar.a();
                        } else {
                            if (i2 != 4) {
                                return false;
                            }
                            cocVar.b(message.arg1, (xe4) message.obj);
                        }
                    } catch (RuntimeException e) {
                        cocVar.b(2, xe4.d(e));
                    } catch (xe4 e2) {
                        cocVar.b(2, e2);
                    }
                }
                return true;
        }
    }
}
