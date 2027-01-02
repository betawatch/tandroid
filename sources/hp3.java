// default package

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hp3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hp3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((lp3) obj).handleMessage(message);
                return true;
            case 1:
                m96 m96Var = (m96) obj;
                k96 k96Var = m96Var.d;
                k96Var.getClass();
                Iterator it = m96Var.e.iterator();
                while (it.hasNext()) {
                    l96 l96Var = (l96) it.next();
                    if (!l96Var.d && l96Var.c) {
                        xk4 p = l96Var.b.p();
                        l96Var.b = new n41();
                        l96Var.c = false;
                        k96Var.h(l96Var.a, p);
                    }
                    reb rebVar = m96Var.c;
                    rebVar.getClass();
                    if (rebVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                mb0 mb0Var = (mb0) obj;
                int i = message.what;
                if (i == 1) {
                    ((ibb) mb0Var.g).a();
                } else if (i == 2) {
                    ((oc) mb0Var.h).j();
                } else if (i == 3) {
                    ((jbb) mb0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((kbb) mb0Var.j).a();
                }
                return true;
            default:
                x9f x9fVar = (x9f) obj;
                if (!x9fVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 == 1) {
                            ArrayList arrayList = x9fVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((l7a) arrayList.get(i3)).start();
                            }
                        } else if (i2 == 2) {
                            x9fVar.m.add((ns9) message.obj);
                            if (!x9fVar.v) {
                                x9fVar.i.j(3);
                                x9fVar.v = true;
                            }
                        } else if (i2 == 3) {
                            x9fVar.a();
                        } else {
                            if (i2 != 4) {
                                return false;
                            }
                            x9fVar.b(message.arg1, (j74) message.obj);
                        }
                    } catch (j74 e) {
                        x9fVar.b(2, e);
                    } catch (RuntimeException e2) {
                        x9fVar.b(2, j74.d(e2));
                    }
                }
                return true;
        }
    }
}
