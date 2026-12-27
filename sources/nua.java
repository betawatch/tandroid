// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nua {
    public final rvd a;
    public final lc3 b;
    public final AtomicReference c;

    public nua(c23 c23Var, rvd rvdVar, lc3 lc3Var) {
        c23Var.getClass();
        rvdVar.getClass();
        lc3Var.getClass();
        this.a = rvdVar;
        this.b = lc3Var;
        this.c = new AtomicReference();
        i2g.b(fng.a(c23Var), new lua(this, null, (byte) 0));
    }

    public final zra a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = h2g.a(new lua(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (zra) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return rvd.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(zra zraVar, q13 q13Var) {
        mua muaVar;
        int i;
        if (q13Var instanceof mua) {
            muaVar = (mua) q13Var;
            int i2 = muaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                muaVar.c = i2 - TLObject.FLAG_31;
                Object obj = muaVar.a;
                i = muaVar.c;
                if (i != 0) {
                    q5h.b(obj);
                    lc3 lc3Var = this.b;
                    sc3 sc3Var = new sc3(zraVar, null);
                    muaVar.c = 1;
                    Object a = lc3Var.a(sc3Var, muaVar);
                    l23 l23Var = l23.a;
                    if (a == l23Var) {
                        return l23Var;
                    }
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q5h.b(obj);
                }
                return rde.a;
            }
        }
        muaVar = new mua(this, q13Var);
        Object obj2 = muaVar.a;
        i = muaVar.c;
        if (i != 0) {
        }
        return rde.a;
    }
}
