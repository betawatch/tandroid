// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qja {
    public final b0c a;
    public final v93 b;
    public final AtomicReference c;

    public qja(qz2 qz2Var, b0c b0cVar, v93 v93Var) {
        qz2Var.getClass();
        b0cVar.getClass();
        v93Var.getClass();
        this.a = b0cVar;
        this.b = v93Var;
        this.c = new AtomicReference();
        q3e.b(nne.a(qz2Var), new oja(this, null, (byte) 0));
    }

    public final dha a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = l3e.a(new oja(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (dha) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return b0c.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(dha dhaVar, ez2 ez2Var) {
        pja pjaVar;
        int i;
        if (ez2Var instanceof pja) {
            pjaVar = (pja) ez2Var;
            int i2 = pjaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                pjaVar.c = i2 - TLObject.FLAG_31;
                Object obj = pjaVar.a;
                i = pjaVar.c;
                if (i != 0) {
                    w6f.b(obj);
                    v93 v93Var = this.b;
                    ca3 ca3Var = new ca3(dhaVar, null);
                    pjaVar.c = 1;
                    Object a = v93Var.a(ca3Var, pjaVar);
                    zz2 zz2Var = zz2.a;
                    if (a == zz2Var) {
                        return zz2Var;
                    }
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w6f.b(obj);
                }
                return mhc.a;
            }
        }
        pjaVar = new pja(this, ez2Var);
        Object obj2 = pjaVar.a;
        i = pjaVar.c;
        if (i != 0) {
        }
        return mhc.a;
    }
}
