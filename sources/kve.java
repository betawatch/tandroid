// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class kve {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(qp4 qp4Var, rp4 rp4Var, bz2 bz2Var) {
        zp4 zp4Var;
        int i;
        of9 of9Var;
        Throwable th;
        rz5 rz5Var;
        CancellationException cancellationException;
        if (bz2Var instanceof zp4) {
            zp4Var = (zp4) bz2Var;
            int i2 = zp4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zp4Var.c = i2 - TLObject.FLAG_31;
                Object obj = zp4Var.b;
                i = zp4Var.c;
                if (i != 0) {
                    i6f.b(obj);
                    of9 of9Var2 = new of9();
                    try {
                        rp4 bq4Var = new bq4(rp4Var, of9Var2);
                        zp4Var.a = of9Var2;
                        zp4Var.c = 1;
                        Object j = qp4Var.j(bq4Var, zp4Var);
                        xz2 xz2Var = xz2.a;
                        if (j == xz2Var) {
                            return xz2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        of9Var = of9Var2;
                        th = (Throwable) of9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    of9Var = zp4Var.a;
                    try {
                        i6f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) of9Var.a;
                        if ((th == null && th.equals(th)) || ((rz5Var = (rz5) zp4Var.getContext().get(zj5.c)) != null && rz5Var.isCancelled() && (cancellationException = rz5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            bte.a(th, th);
                            throw th;
                        }
                        bte.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        zp4Var = new zp4(bz2Var);
        Object obj2 = zp4Var.b;
        i = zp4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
