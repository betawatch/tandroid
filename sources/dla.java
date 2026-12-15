// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dla {
    public final z1c a;
    public final ja3 b;
    public final AtomicReference c;

    public dla(d03 d03Var, z1c z1cVar, ja3 ja3Var) {
        d03Var.getClass();
        z1cVar.getClass();
        ja3Var.getClass();
        this.a = z1cVar;
        this.b = ja3Var;
        this.c = new AtomicReference();
        s5e.b(vpe.a(d03Var), new bla(this, null, (byte) 0));
    }

    public final qia a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = n5e.a(new bla(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (qia) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return z1c.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(qia qiaVar, rz2 rz2Var) {
        cla claVar;
        int i;
        if (rz2Var instanceof cla) {
            claVar = (cla) rz2Var;
            int i2 = claVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                claVar.c = i2 - TLObject.FLAG_31;
                Object obj = claVar.a;
                i = claVar.c;
                if (i != 0) {
                    a9f.b(obj);
                    ja3 ja3Var = this.b;
                    qa3 qa3Var = new qa3(qiaVar, null);
                    claVar.c = 1;
                    Object a = ja3Var.a(qa3Var, claVar);
                    m03 m03Var = m03.a;
                    if (a == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a9f.b(obj);
                }
                return mjc.a;
            }
        }
        claVar = new cla(this, rz2Var);
        Object obj2 = claVar.a;
        i = claVar.c;
        if (i != 0) {
        }
        return mjc.a;
    }
}
