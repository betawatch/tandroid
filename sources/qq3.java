// default package

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class qq3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((uq3) obj).handleMessage(message);
                return true;
            case 1:
                pb6 pb6Var = (pb6) obj;
                nb6 nb6Var = pb6Var.d;
                nb6Var.getClass();
                Iterator it = pb6Var.e.iterator();
                while (it.hasNext()) {
                    ob6 ob6Var = (ob6) it.next();
                    if (!ob6Var.d && ob6Var.c) {
                        rm4 g = ob6Var.b.g();
                        ob6Var.b = new t41();
                        ob6Var.c = false;
                        nb6Var.h(ob6Var.a, g);
                    }
                    zjb zjbVar = pb6Var.c;
                    zjbVar.getClass();
                    if (zjbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                nb0 nb0Var = (nb0) obj;
                int i = message.what;
                if (i == 1) {
                    ((qgb) nb0Var.g).a();
                } else if (i == 2) {
                    ((oc) nb0Var.h).j();
                } else if (i == 3) {
                    ((rgb) nb0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((sgb) nb0Var.j).a();
                }
                return true;
            default:
                v9f v9fVar = (v9f) obj;
                if (!v9fVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 == 1) {
                            ArrayList arrayList = v9fVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((yba) arrayList.get(i3)).start();
                            }
                        } else if (i2 == 2) {
                            v9fVar.m.add((vw9) message.obj);
                            if (!v9fVar.v) {
                                v9fVar.i.j(3);
                                v9fVar.v = true;
                            }
                        } else if (i2 == 3) {
                            v9fVar.a();
                        } else {
                            if (i2 != 4) {
                                return false;
                            }
                            v9fVar.b(message.arg1, (b94) message.obj);
                        }
                    } catch (b94 e) {
                        v9fVar.b(2, e);
                    } catch (RuntimeException e2) {
                        v9fVar.b(2, b94.d(e2));
                    }
                }
                return true;
        }
    }
}
