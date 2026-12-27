// default package

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class fv3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jv3) obj).handleMessage(message);
                return true;
            case 1:
                cl6 cl6Var = (cl6) obj;
                al6 al6Var = cl6Var.d;
                al6Var.getClass();
                Iterator it = cl6Var.e.iterator();
                while (it.hasNext()) {
                    bl6 bl6Var = (bl6) it.next();
                    if (!bl6Var.d && bl6Var.c) {
                        zs4 f = bl6Var.b.f();
                        bl6Var.b = new g61();
                        bl6Var.c = false;
                        al6Var.g(bl6Var.a, f);
                    }
                    tzb tzbVar = cl6Var.c;
                    tzbVar.getClass();
                    if (tzbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                ic0 ic0Var = (ic0) obj;
                int i = message.what;
                if (i == 1) {
                    ((pwb) ic0Var.g).a();
                } else if (i == 2) {
                    ((qwb) ic0Var.h).a();
                } else if (i == 3) {
                    ((rwb) ic0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((swb) ic0Var.j).a();
                }
                return true;
            default:
                u5e u5eVar = (u5e) obj;
                if (!u5eVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 == 1) {
                            ArrayList arrayList = u5eVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((ppa) arrayList.get(i3)).start();
                            }
                        } else if (i2 == 2) {
                            u5eVar.m.add((q9a) message.obj);
                            if (!u5eVar.v) {
                                u5eVar.i.j(3);
                                u5eVar.v = true;
                            }
                        } else if (i2 == 3) {
                            u5eVar.a();
                        } else {
                            if (i2 != 4) {
                                return false;
                            }
                            u5eVar.b(message.arg1, (pe4) message.obj);
                        }
                    } catch (RuntimeException e) {
                        u5eVar.b(2, pe4.d(e));
                    } catch (pe4 e2) {
                        u5eVar.b(2, e2);
                    }
                }
                return true;
        }
    }
}
