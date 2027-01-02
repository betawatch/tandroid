// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class uxh {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(zm4 zm4Var, an4 an4Var, iw2 iw2Var) {
        hn4 hn4Var;
        int i;
        j99 j99Var;
        Throwable th;
        vw5 vw5Var;
        CancellationException cancellationException;
        if (iw2Var instanceof hn4) {
            hn4Var = (hn4) iw2Var;
            int i2 = hn4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hn4Var.c = i2 - TLObject.FLAG_31;
                Object obj = hn4Var.b;
                i = hn4Var.c;
                if (i != 0) {
                    d8i.b(obj);
                    j99 j99Var2 = new j99();
                    try {
                        an4 jn4Var = new jn4(an4Var, j99Var2);
                        hn4Var.a = j99Var2;
                        hn4Var.c = 1;
                        Object q = zm4Var.q(jn4Var, hn4Var);
                        dx2 dx2Var = dx2.a;
                        if (q == dx2Var) {
                            return dx2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j99Var = j99Var2;
                        th = (Throwable) j99Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j99Var = hn4Var.a;
                    try {
                        d8i.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) j99Var.a;
                        if ((th == null && th.equals(th)) || ((vw5Var = (vw5) hn4Var.getContext().get(qh7.c)) != null && vw5Var.isCancelled() && (cancellationException = vw5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            ewh.a(th, th);
                            throw th;
                        }
                        ewh.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        hn4Var = new hn4(iw2Var);
        Object obj2 = hn4Var.b;
        i = hn4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
