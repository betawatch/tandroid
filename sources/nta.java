// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nta {
    public final eud a;
    public final kc3 b;
    public final AtomicReference c;

    public nta(b23 b23Var, eud eudVar, kc3 kc3Var) {
        b23Var.getClass();
        eudVar.getClass();
        kc3Var.getClass();
        this.a = eudVar;
        this.b = kc3Var;
        this.c = new AtomicReference();
        z0g.b(amg.a(b23Var), new lta(this, null, (byte) 0));
    }

    public final ara a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = t0g.a(new lta(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (ara) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return eud.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(ara araVar, p13 p13Var) {
        mta mtaVar;
        int i;
        if (p13Var instanceof mta) {
            mtaVar = (mta) p13Var;
            int i2 = mtaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mtaVar.c = i2 - TLObject.FLAG_31;
                Object obj = mtaVar.a;
                i = mtaVar.c;
                if (i != 0) {
                    c4h.b(obj);
                    kc3 kc3Var = this.b;
                    rc3 rc3Var = new rc3(araVar, null);
                    mtaVar.c = 1;
                    Object a = kc3Var.a(rc3Var, mtaVar);
                    k23 k23Var = k23.a;
                    if (a == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c4h.b(obj);
                }
                return fce.a;
            }
        }
        mtaVar = new mta(this, p13Var);
        Object obj2 = mtaVar.a;
        i = mtaVar.c;
        if (i != 0) {
        }
        return fce.a;
    }
}
