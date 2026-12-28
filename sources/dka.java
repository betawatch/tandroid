// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dka {
    public final tme a;
    public final o93 b;
    public final AtomicReference c;

    public dka(hz2 hz2Var, tme tmeVar, o93 o93Var) {
        hz2Var.getClass();
        tmeVar.getClass();
        o93Var.getClass();
        this.a = tmeVar;
        this.b = o93Var;
        this.c = new AtomicReference();
        atg.b(bfh.a(hz2Var), new bka(this, null, (byte) 0));
    }

    public final rha a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = zsg.a(new bka(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (rha) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return tme.a().c - l.longValue() >= ((long) num.intValue());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(4:18|19|20|(1:22))|11|12|13))|25|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
    
        android.util.Log.w("FirebaseSessions", "Failed to update config values: " + r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(rha rhaVar, vy2 vy2Var) {
        cka ckaVar;
        int i;
        if (vy2Var instanceof cka) {
            ckaVar = (cka) vy2Var;
            int i2 = ckaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ckaVar.c = i2 - TLObject.FLAG_31;
                Object obj = ckaVar.a;
                i = ckaVar.c;
                if (i != 0) {
                    gwh.b(obj);
                    o93 o93Var = this.b;
                    v93 v93Var = new v93(rhaVar, null);
                    ckaVar.c = 1;
                    Object a = o93Var.a(v93Var, ckaVar);
                    qz2 qz2Var = qz2.a;
                    if (a == qz2Var) {
                        return qz2Var;
                    }
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gwh.b(obj);
                }
                return j4f.a;
            }
        }
        ckaVar = new cka(this, vy2Var);
        Object obj2 = ckaVar.a;
        i = ckaVar.c;
        if (i != 0) {
        }
        return j4f.a;
    }
}
