// default package

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fu3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fu3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ju3) obj).handleMessage(message);
                return true;
            case 1:
                bk6 bk6Var = (bk6) obj;
                zj6 zj6Var = bk6Var.d;
                zj6Var.getClass();
                Iterator it = bk6Var.e.iterator();
                while (it.hasNext()) {
                    ak6 ak6Var = (ak6) it.next();
                    if (!ak6Var.d && ak6Var.c) {
                        bs4 f = ak6Var.b.f();
                        ak6Var.b = new n51();
                        ak6Var.c = false;
                        zj6Var.d(ak6Var.a, f);
                    }
                    fzb fzbVar = bk6Var.c;
                    fzbVar.getClass();
                    if (fzbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                kb0 kb0Var = (kb0) obj;
                int i = message.what;
                if (i == 1) {
                    ((tvb) kb0Var.g).a();
                } else if (i == 2) {
                    ((uvb) kb0Var.h).a();
                } else if (i == 3) {
                    ((vvb) kb0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((wvb) kb0Var.j).a();
                }
                return true;
            default:
                ylc ylcVar = (ylc) obj;
                if (!ylcVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 == 1) {
                            ArrayList arrayList = ylcVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((fpa) arrayList.get(i3)).start();
                            }
                        } else if (i2 == 2) {
                            ylcVar.m.add((j9a) message.obj);
                            if (!ylcVar.v) {
                                ylcVar.i.j(3);
                                ylcVar.v = true;
                            }
                        } else if (i2 == 3) {
                            ylcVar.a();
                        } else {
                            if (i2 != 4) {
                                return false;
                            }
                            ylcVar.b(message.arg1, (td4) message.obj);
                        }
                    } catch (RuntimeException e) {
                        ylcVar.b(2, td4.d(e));
                    } catch (td4 e2) {
                        ylcVar.b(2, e2);
                    }
                }
                return true;
        }
    }
}
