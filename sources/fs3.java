// default package

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class fs3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fs3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((js3) obj).handleMessage(message);
                return true;
            case 1:
                ze6 ze6Var = (ze6) obj;
                xe6 xe6Var = ze6Var.d;
                xe6Var.getClass();
                Iterator it = ze6Var.e.iterator();
                while (it.hasNext()) {
                    ye6 ye6Var = (ye6) it.next();
                    if (!ye6Var.d && ye6Var.c) {
                        cp4 h = ye6Var.b.h();
                        ye6Var.b = new e51();
                        ye6Var.c = false;
                        xe6Var.h(ye6Var.a, h);
                    }
                    cpb cpbVar = ze6Var.c;
                    cpbVar.getClass();
                    if (cpbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                sb0 sb0Var = (sb0) obj;
                int i = message.what;
                if (i == 1) {
                    ((zlb) sb0Var.g).a();
                } else if (i == 2) {
                    ((amb) sb0Var.h).a();
                } else if (i == 3) {
                    ((bmb) sb0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((cmb) sb0Var.j).a();
                }
                return true;
            default:
                iye iyeVar = (iye) obj;
                if (!iyeVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 == 1) {
                            ArrayList arrayList = iyeVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((lga) arrayList.get(i3)).start();
                            }
                        } else if (i2 == 2) {
                            iyeVar.m.add((a1a) message.obj);
                            if (!iyeVar.v) {
                                iyeVar.i.j(3);
                                iyeVar.v = true;
                            }
                        } else if (i2 == 3) {
                            iyeVar.a();
                        } else {
                            if (i2 != 4) {
                                return false;
                            }
                            iyeVar.b(message.arg1, (bb4) message.obj);
                        }
                    } catch (bb4 e) {
                        iyeVar.b(2, e);
                    } catch (RuntimeException e2) {
                        iyeVar.b(2, bb4.d(e2));
                    }
                }
                return true;
        }
    }
}
