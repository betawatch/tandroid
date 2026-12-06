// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cja {
    public final mzb a;
    public final s93 b;
    public final AtomicReference c;

    public cja(oz2 oz2Var, mzb mzbVar, s93 s93Var) {
        oz2Var.getClass();
        mzbVar.getClass();
        s93Var.getClass();
        this.a = mzbVar;
        this.b = s93Var;
        this.c = new AtomicReference();
        e3e.b(cne.a(oz2Var), new aja(this, null, (byte) 0));
    }

    public final qga a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = z2e.a(new aja(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (qga) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return mzb.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(qga qgaVar, cz2 cz2Var) {
        bja bjaVar;
        int i;
        if (cz2Var instanceof bja) {
            bjaVar = (bja) cz2Var;
            int i2 = bjaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                bjaVar.c = i2 - TLObject.FLAG_31;
                Object obj = bjaVar.a;
                i = bjaVar.c;
                if (i != 0) {
                    i6f.b(obj);
                    s93 s93Var = this.b;
                    z93 z93Var = new z93(qgaVar, null);
                    bjaVar.c = 1;
                    Object a = s93Var.a(z93Var, bjaVar);
                    xz2 xz2Var = xz2.a;
                    if (a == xz2Var) {
                        return xz2Var;
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6f.b(obj);
                }
                return chc.a;
            }
        }
        bjaVar = new bja(this, cz2Var);
        Object obj2 = bjaVar.a;
        i = bjaVar.c;
        if (i != 0) {
        }
        return chc.a;
    }
}
