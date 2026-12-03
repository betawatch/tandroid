// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jha {
    public final oxb a;
    public final n93 b;
    public final AtomicReference c;

    public jha(jz2 jz2Var, oxb oxbVar, n93 n93Var) {
        jz2Var.getClass();
        oxbVar.getClass();
        n93Var.getClass();
        this.a = oxbVar;
        this.b = n93Var;
        this.c = new AtomicReference();
        j1e.b(hle.a(jz2Var), new hha(this, null, (byte) 0));
    }

    public final xea a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = e1e.a(new hha(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (xea) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return oxb.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(xea xeaVar, xy2 xy2Var) {
        iha ihaVar;
        int i;
        if (xy2Var instanceof iha) {
            ihaVar = (iha) xy2Var;
            int i2 = ihaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ihaVar.c = i2 - TLObject.FLAG_31;
                Object obj = ihaVar.a;
                i = ihaVar.c;
                if (i != 0) {
                    j4f.b(obj);
                    n93 n93Var = this.b;
                    u93 u93Var = new u93(xeaVar, null);
                    ihaVar.c = 1;
                    Object a = n93Var.a(u93Var, ihaVar);
                    sz2 sz2Var = sz2.a;
                    if (a == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                return ffc.a;
            }
        }
        ihaVar = new iha(this, xy2Var);
        Object obj2 = ihaVar.a;
        i = ihaVar.c;
        if (i != 0) {
        }
        return ffc.a;
    }
}
