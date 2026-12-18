// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class eta {
    public final lac a;
    public final pb3 b;
    public final AtomicReference c;

    public eta(i13 i13Var, lac lacVar, pb3 pb3Var) {
        i13Var.getClass();
        lacVar.getClass();
        pb3Var.getClass();
        this.a = lacVar;
        this.b = pb3Var;
        this.c = new AtomicReference();
        lge.b(h1f.a(i13Var), new cta(this, null, (byte) 0));
    }

    public final qqa a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = ige.a(new cta(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (qqa) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return lac.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(qqa qqaVar, w03 w03Var) {
        dta dtaVar;
        int i;
        if (w03Var instanceof dta) {
            dtaVar = (dta) w03Var;
            int i2 = dtaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                dtaVar.c = i2 - TLObject.FLAG_31;
                Object obj = dtaVar.a;
                i = dtaVar.c;
                if (i != 0) {
                    wjf.b(obj);
                    pb3 pb3Var = this.b;
                    wb3 wb3Var = new wb3(qqaVar, null);
                    dtaVar.c = 1;
                    Object a = pb3Var.a(wb3Var, dtaVar);
                    r13 r13Var = r13.a;
                    if (a == r13Var) {
                        return r13Var;
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wjf.b(obj);
                }
                return fsc.a;
            }
        }
        dtaVar = new dta(this, w03Var);
        Object obj2 = dtaVar.a;
        i = dtaVar.c;
        if (i != 0) {
        }
        return fsc.a;
    }
}
