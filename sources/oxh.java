// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class oxh {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(to4 to4Var, uo4 uo4Var, hx2 hx2Var) {
        bp4 bp4Var;
        int i;
        cd9 cd9Var;
        Throwable th;
        xy5 xy5Var;
        CancellationException cancellationException;
        if (hx2Var instanceof bp4) {
            bp4Var = (bp4) hx2Var;
            int i2 = bp4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                bp4Var.c = i2 - TLObject.FLAG_31;
                Object obj = bp4Var.b;
                i = bp4Var.c;
                if (i != 0) {
                    x7i.b(obj);
                    cd9 cd9Var2 = new cd9();
                    try {
                        uo4 dp4Var = new dp4(uo4Var, cd9Var2);
                        bp4Var.a = cd9Var2;
                        bp4Var.c = 1;
                        Object o = to4Var.o(dp4Var, bp4Var);
                        dy2 dy2Var = dy2.a;
                        if (o == dy2Var) {
                            return dy2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cd9Var = cd9Var2;
                        th = (Throwable) cd9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    cd9Var = bp4Var.a;
                    try {
                        x7i.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) cd9Var.a;
                        if ((th == null && th.equals(th)) || ((xy5Var = (xy5) bp4Var.getContext().get(fk7.c)) != null && xy5Var.isCancelled() && (cancellationException = xy5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            gwh.a(th, th);
                            throw th;
                        }
                        gwh.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        bp4Var = new bp4(hx2Var);
        Object obj2 = bp4Var.b;
        i = bp4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
