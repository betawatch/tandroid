// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gla {
    public final d2c a;
    public final ja3 b;
    public final AtomicReference c;

    public gla(d03 d03Var, d2c d2cVar, ja3 ja3Var) {
        d03Var.getClass();
        d2cVar.getClass();
        ja3Var.getClass();
        this.a = d2cVar;
        this.b = ja3Var;
        this.c = new AtomicReference();
        w5e.b(zpe.a(d03Var), new ela(this, null, (byte) 0));
    }

    public final tia a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = r5e.a(new ela(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (tia) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return d2c.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(tia tiaVar, rz2 rz2Var) {
        fla flaVar;
        int i;
        if (rz2Var instanceof fla) {
            flaVar = (fla) rz2Var;
            int i2 = flaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                flaVar.c = i2 - TLObject.FLAG_31;
                Object obj = flaVar.a;
                i = flaVar.c;
                if (i != 0) {
                    e9f.b(obj);
                    ja3 ja3Var = this.b;
                    qa3 qa3Var = new qa3(tiaVar, null);
                    flaVar.c = 1;
                    Object a = ja3Var.a(qa3Var, flaVar);
                    m03 m03Var = m03.a;
                    if (a == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (i != 1) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e9f.b(obj);
                }
                return qjc.a;
            }
        }
        flaVar = new fla(this, rz2Var);
        Object obj2 = flaVar.a;
        i = flaVar.c;
        if (i != 0) {
        }
        return qjc.a;
    }
}
