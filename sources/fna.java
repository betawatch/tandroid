// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fna {
    public final q4c a;
    public final ea3 b;
    public final AtomicReference c;

    public fna(a03 a03Var, q4c q4cVar, ea3 ea3Var) {
        a03Var.getClass();
        q4cVar.getClass();
        ea3Var.getClass();
        this.a = q4cVar;
        this.b = ea3Var;
        this.c = new AtomicReference();
        y8e.b(use.a(a03Var), new dna(this, null, (byte) 0));
    }

    public final pka a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = s8e.a(new dna(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (pka) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return q4c.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(pka pkaVar, oz2 oz2Var) {
        ena enaVar;
        int i;
        if (oz2Var instanceof ena) {
            enaVar = (ena) oz2Var;
            int i2 = enaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                enaVar.c = i2 - TLObject.FLAG_31;
                Object obj = enaVar.a;
                i = enaVar.c;
                if (i != 0) {
                    icf.b(obj);
                    ea3 ea3Var = this.b;
                    la3 la3Var = new la3(pkaVar, null);
                    enaVar.c = 1;
                    Object a = ea3Var.a(la3Var, enaVar);
                    j03 j03Var = j03.a;
                    if (a == j03Var) {
                        return j03Var;
                    }
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    icf.b(obj);
                }
                return emc.a;
            }
        }
        enaVar = new ena(this, oz2Var);
        Object obj2 = enaVar.a;
        i = enaVar.c;
        if (i != 0) {
        }
        return emc.a;
    }
}
