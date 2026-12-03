// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class pte {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(ep4 ep4Var, fp4 fp4Var, wy2 wy2Var) {
        mp4 mp4Var;
        int i;
        yd9 yd9Var;
        Throwable th;
        az5 az5Var;
        CancellationException cancellationException;
        if (wy2Var instanceof mp4) {
            mp4Var = (mp4) wy2Var;
            int i2 = mp4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mp4Var.c = i2 - TLObject.FLAG_31;
                Object obj = mp4Var.b;
                i = mp4Var.c;
                if (i != 0) {
                    j4f.b(obj);
                    yd9 yd9Var2 = new yd9();
                    try {
                        fp4 op4Var = new op4(fp4Var, yd9Var2);
                        mp4Var.a = yd9Var2;
                        mp4Var.c = 1;
                        Object k = ep4Var.k(op4Var, mp4Var);
                        sz2 sz2Var = sz2.a;
                        if (k == sz2Var) {
                            return sz2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        yd9Var = yd9Var2;
                        th = (Throwable) yd9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yd9Var = mp4Var.a;
                    try {
                        j4f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) yd9Var.a;
                        if ((th == null && th.equals(th)) || ((az5Var = (az5) mp4Var.getContext().get(jj5.c)) != null && az5Var.isCancelled() && (cancellationException = az5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            gre.a(th, th);
                            throw th;
                        }
                        gre.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        mp4Var = new mp4(wy2Var);
        Object obj2 = mp4Var.b;
        i = mp4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
