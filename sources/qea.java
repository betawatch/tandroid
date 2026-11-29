// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qea {
    public final uub a;
    public final w83 b;
    public final AtomicReference c;

    public qea(sy2 sy2Var, uub uubVar, w83 w83Var) {
        sy2Var.getClass();
        uubVar.getClass();
        w83Var.getClass();
        this.a = uubVar;
        this.b = w83Var;
        this.c = new AtomicReference();
        vxd.b(nhe.a(sy2Var), new oea(this, null, (byte) 0));
    }

    public final eca a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = pxd.a(new oea(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (eca) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return uub.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(eca ecaVar, gy2 gy2Var) {
        pea peaVar;
        int i;
        if (gy2Var instanceof pea) {
            peaVar = (pea) gy2Var;
            int i2 = peaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                peaVar.c = i2 - TLObject.FLAG_31;
                Object obj = peaVar.a;
                i = peaVar.c;
                if (i != 0) {
                    w0f.b(obj);
                    w83 w83Var = this.b;
                    d93 d93Var = new d93(ecaVar, null);
                    peaVar.c = 1;
                    Object a = w83Var.a(d93Var, peaVar);
                    bz2 bz2Var = bz2.a;
                    if (a == bz2Var) {
                        return bz2Var;
                    }
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w0f.b(obj);
                }
                return icc.a;
            }
        }
        peaVar = new pea(this, gy2Var);
        Object obj2 = peaVar.a;
        i = peaVar.c;
        if (i != 0) {
        }
        return icc.a;
    }
}
