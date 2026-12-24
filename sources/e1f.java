// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class e1f {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(jq4 jq4Var, kq4 kq4Var, nz2 nz2Var) {
        rq4 rq4Var;
        int i;
        mj9 mj9Var;
        Throwable th;
        f26 f26Var;
        CancellationException cancellationException;
        if (nz2Var instanceof rq4) {
            rq4Var = (rq4) nz2Var;
            int i2 = rq4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                rq4Var.c = i2 - TLObject.FLAG_31;
                Object obj = rq4Var.b;
                i = rq4Var.c;
                if (i != 0) {
                    icf.b(obj);
                    mj9 mj9Var2 = new mj9();
                    try {
                        kq4 tq4Var = new tq4(kq4Var, mj9Var2);
                        rq4Var.a = mj9Var2;
                        rq4Var.c = 1;
                        Object e = jq4Var.e(tq4Var, rq4Var);
                        j03 j03Var = j03.a;
                        if (e == j03Var) {
                            return j03Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        mj9Var = mj9Var2;
                        th = (Throwable) mj9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mj9Var = rq4Var.a;
                    try {
                        icf.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) mj9Var.a;
                        if ((th == null && th.equals(th)) || ((f26Var = (f26) rq4Var.getContext().get(nm5.c)) != null && f26Var.isCancelled() && (cancellationException = f26Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            aze.a(th, th);
                            throw th;
                        }
                        aze.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        rq4Var = new rq4(nz2Var);
        Object obj2 = rq4Var.b;
        i = rq4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
