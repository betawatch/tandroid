// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kea {
    public final iub a;
    public final x73 b;
    public final AtomicReference c;

    public kea(vx2 vx2Var, iub iubVar, x73 x73Var) {
        vx2Var.getClass();
        iubVar.getClass();
        x73Var.getClass();
        this.a = iubVar;
        this.b = x73Var;
        this.c = new AtomicReference();
        cxd.b(uge.a(vx2Var), new iea(this, null, (byte) 0));
    }

    public final yba a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = vwd.a(new iea(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (yba) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return iub.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(yba ybaVar, jx2 jx2Var) {
        jea jeaVar;
        int i;
        if (jx2Var instanceof jea) {
            jeaVar = (jea) jx2Var;
            int i2 = jeaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jeaVar.c = i2 - TLObject.FLAG_31;
                Object obj = jeaVar.a;
                i = jeaVar.c;
                if (i != 0) {
                    k0f.b(obj);
                    x73 x73Var = this.b;
                    e83 e83Var = new e83(ybaVar, null);
                    jeaVar.c = 1;
                    Object a = x73Var.a(e83Var, jeaVar);
                    ey2 ey2Var = ey2.a;
                    if (a == ey2Var) {
                        return ey2Var;
                    }
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k0f.b(obj);
                }
                return xbc.a;
            }
        }
        jeaVar = new jea(this, jx2Var);
        Object obj2 = jeaVar.a;
        i = jeaVar.c;
        if (i != 0) {
        }
        return xbc.a;
    }
}
