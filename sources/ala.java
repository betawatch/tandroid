// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ala {
    public final s1c a;
    public final ja3 b;
    public final AtomicReference c;

    public ala(d03 d03Var, s1c s1cVar, ja3 ja3Var) {
        d03Var.getClass();
        s1cVar.getClass();
        ja3Var.getClass();
        this.a = s1cVar;
        this.b = ja3Var;
        this.c = new AtomicReference();
        i5e.b(lpe.a(d03Var), new yka(this, null, (byte) 0));
    }

    public final nia a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = d5e.a(new yka(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (nia) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return s1c.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(nia niaVar, rz2 rz2Var) {
        zka zkaVar;
        int i;
        if (rz2Var instanceof zka) {
            zkaVar = (zka) rz2Var;
            int i2 = zkaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zkaVar.c = i2 - TLObject.FLAG_31;
                Object obj = zkaVar.a;
                i = zkaVar.c;
                if (i != 0) {
                    q8f.b(obj);
                    ja3 ja3Var = this.b;
                    qa3 qa3Var = new qa3(niaVar, null);
                    zkaVar.c = 1;
                    Object a = ja3Var.a(qa3Var, zkaVar);
                    m03 m03Var = m03.a;
                    if (a == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (i != 1) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q8f.b(obj);
                }
                return fjc.a;
            }
        }
        zkaVar = new zka(this, rz2Var);
        Object obj2 = zkaVar.a;
        i = zkaVar.c;
        if (i != 0) {
        }
        return fjc.a;
    }
}
