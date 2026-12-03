// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kha {
    public final oxb a;
    public final o93 b;
    public final AtomicReference c;

    public kha(kz2 kz2Var, oxb oxbVar, o93 o93Var) {
        kz2Var.getClass();
        oxbVar.getClass();
        o93Var.getClass();
        this.a = oxbVar;
        this.b = o93Var;
        this.c = new AtomicReference();
        j1e.b(hle.a(kz2Var), new iha(this, null, (byte) 0));
    }

    public final yea a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = e1e.a(new iha(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (yea) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return oxb.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(yea yeaVar, yy2 yy2Var) {
        jha jhaVar;
        int i;
        if (yy2Var instanceof jha) {
            jhaVar = (jha) yy2Var;
            int i2 = jhaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jhaVar.c = i2 - TLObject.FLAG_31;
                Object obj = jhaVar.a;
                i = jhaVar.c;
                if (i != 0) {
                    j4f.b(obj);
                    o93 o93Var = this.b;
                    v93 v93Var = new v93(yeaVar, null);
                    jhaVar.c = 1;
                    Object a = o93Var.a(v93Var, jhaVar);
                    tz2 tz2Var = tz2.a;
                    if (a == tz2Var) {
                        return tz2Var;
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                return gfc.a;
            }
        }
        jhaVar = new jha(this, yy2Var);
        Object obj2 = jhaVar.a;
        i = jhaVar.c;
        if (i != 0) {
        }
        return gfc.a;
    }
}
