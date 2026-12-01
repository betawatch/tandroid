// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class uga {
    public final uwb a;
    public final u83 b;
    public final AtomicReference c;

    public uga(qy2 qy2Var, uwb uwbVar, u83 u83Var) {
        qy2Var.getClass();
        uwbVar.getClass();
        u83Var.getClass();
        this.a = uwbVar;
        this.b = u83Var;
        this.c = new AtomicReference();
        j0e.b(ike.a(qy2Var), new sga(this, null, (byte) 0));
    }

    public final iea a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = e0e.a(new sga(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (iea) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return uwb.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(iea ieaVar, ey2 ey2Var) {
        tga tgaVar;
        int i;
        if (ey2Var instanceof tga) {
            tgaVar = (tga) ey2Var;
            int i2 = tgaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                tgaVar.c = i2 - TLObject.FLAG_31;
                Object obj = tgaVar.a;
                i = tgaVar.c;
                if (i != 0) {
                    l3f.b(obj);
                    u83 u83Var = this.b;
                    b93 b93Var = new b93(ieaVar, null);
                    tgaVar.c = 1;
                    Object a = u83Var.a(b93Var, tgaVar);
                    zy2 zy2Var = zy2.a;
                    if (a == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (i != 1) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l3f.b(obj);
                }
                return jec.a;
            }
        }
        tgaVar = new tga(this, ey2Var);
        Object obj2 = tgaVar.a;
        i = tgaVar.c;
        if (i != 0) {
        }
        return jec.a;
    }
}
