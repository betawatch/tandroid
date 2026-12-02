// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class qte {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(fp4 fp4Var, gp4 gp4Var, wy2 wy2Var) {
        np4 np4Var;
        int i;
        zd9 zd9Var;
        Throwable th;
        bz5 bz5Var;
        CancellationException cancellationException;
        if (wy2Var instanceof np4) {
            np4Var = (np4) wy2Var;
            int i2 = np4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                np4Var.c = i2 - TLObject.FLAG_31;
                Object obj = np4Var.b;
                i = np4Var.c;
                if (i != 0) {
                    k4f.b(obj);
                    zd9 zd9Var2 = new zd9();
                    try {
                        gp4 pp4Var = new pp4(gp4Var, zd9Var2);
                        np4Var.a = zd9Var2;
                        np4Var.c = 1;
                        Object k = fp4Var.k(pp4Var, np4Var);
                        sz2 sz2Var = sz2.a;
                        if (k == sz2Var) {
                            return sz2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        zd9Var = zd9Var2;
                        th = (Throwable) zd9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zd9Var = np4Var.a;
                    try {
                        k4f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) zd9Var.a;
                        if ((th == null && th.equals(th)) || ((bz5Var = (bz5) np4Var.getContext().get(kj5.c)) != null && bz5Var.isCancelled() && (cancellationException = bz5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            hre.a(th, th);
                            throw th;
                        }
                        hre.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        np4Var = new np4(wy2Var);
        Object obj2 = np4Var.b;
        i = np4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
