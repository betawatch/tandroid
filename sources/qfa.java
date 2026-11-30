// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qfa {
    public final pvb a;
    public final a83 b;
    public final AtomicReference c;

    public qfa(xx2 xx2Var, pvb pvbVar, a83 a83Var) {
        xx2Var.getClass();
        pvbVar.getClass();
        a83Var.getClass();
        this.a = pvbVar;
        this.b = a83Var;
        this.c = new AtomicReference();
        czd.b(yie.a(xx2Var), new ofa(this, null, (byte) 0));
    }

    public final eda a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = bzd.a(new ofa(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (eda) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return pvb.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(eda edaVar, lx2 lx2Var) {
        pfa pfaVar;
        int i;
        if (lx2Var instanceof pfa) {
            pfaVar = (pfa) lx2Var;
            int i2 = pfaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                pfaVar.c = i2 - TLObject.FLAG_31;
                Object obj = pfaVar.a;
                i = pfaVar.c;
                if (i != 0) {
                    e2f.b(obj);
                    a83 a83Var = this.b;
                    h83 h83Var = new h83(edaVar, null);
                    pfaVar.c = 1;
                    Object a = a83Var.a(h83Var, pfaVar);
                    gy2 gy2Var = gy2.a;
                    if (a == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e2f.b(obj);
                }
                return edc.a;
            }
        }
        pfaVar = new pfa(this, lx2Var);
        Object obj2 = pfaVar.a;
        i = pfaVar.c;
        if (i != 0) {
        }
        return edc.a;
    }
}
