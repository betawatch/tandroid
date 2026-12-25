// default package

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class kv3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ov3) obj).handleMessage(message);
                return true;
            case 1:
                il6 il6Var = (il6) obj;
                gl6 gl6Var = il6Var.d;
                gl6Var.getClass();
                Iterator it = il6Var.e.iterator();
                while (it.hasNext()) {
                    hl6 hl6Var = (hl6) it.next();
                    if (!hl6Var.d && hl6Var.c) {
                        ft4 f = hl6Var.b.f();
                        hl6Var.b = new l61();
                        hl6Var.c = false;
                        gl6Var.d(hl6Var.a, f);
                    }
                    a0c a0cVar = il6Var.c;
                    a0cVar.getClass();
                    if (a0cVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                kc0 kc0Var = (kc0) obj;
                int i = message.what;
                if (i == 1) {
                    ((wwb) kc0Var.g).a();
                } else if (i == 2) {
                    ((xwb) kc0Var.h).a();
                } else if (i == 3) {
                    ((ywb) kc0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((zwb) kc0Var.j).a();
                }
                return true;
            default:
                umc umcVar = (umc) obj;
                if (!umcVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 == 1) {
                            ArrayList arrayList = umcVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((wpa) arrayList.get(i3)).start();
                            }
                        } else if (i2 == 2) {
                            umcVar.m.add((x9a) message.obj);
                            if (!umcVar.v) {
                                umcVar.i.j(3);
                                umcVar.v = true;
                            }
                        } else if (i2 == 3) {
                            umcVar.a();
                        } else {
                            if (i2 != 4) {
                                return false;
                            }
                            umcVar.b(message.arg1, (ve4) message.obj);
                        }
                    } catch (RuntimeException e) {
                        umcVar.b(2, ve4.d(e));
                    } catch (ve4 e2) {
                        umcVar.b(2, e2);
                    }
                }
                return true;
        }
    }
}
