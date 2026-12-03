// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class kha {
    public final pxb a;
    public final n93 b;
    public final AtomicReference c;

    public kha(jz2 jz2Var, pxb pxbVar, n93 n93Var) {
        jz2Var.getClass();
        pxbVar.getClass();
        n93Var.getClass();
        this.a = pxbVar;
        this.b = n93Var;
        this.c = new AtomicReference();
        k1e.b(ile.a(jz2Var), new iha(this, null, (byte) 0));
    }

    public final yea a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = f1e.a(new iha(this, null, (byte) 1));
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
        return pxb.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(yea yeaVar, xy2 xy2Var) {
        jha jhaVar;
        int i;
        if (xy2Var instanceof jha) {
            jhaVar = (jha) xy2Var;
            int i2 = jhaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jhaVar.c = i2 - TLObject.FLAG_31;
                Object obj = jhaVar.a;
                i = jhaVar.c;
                if (i != 0) {
                    k4f.b(obj);
                    n93 n93Var = this.b;
                    u93 u93Var = new u93(yeaVar, null);
                    jhaVar.c = 1;
                    Object a = n93Var.a(u93Var, jhaVar);
                    sz2 sz2Var = sz2.a;
                    if (a == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k4f.b(obj);
                }
                return gfc.a;
            }
        }
        jhaVar = new jha(this, xy2Var);
        Object obj2 = jhaVar.a;
        i = jhaVar.c;
        if (i != 0) {
        }
        return gfc.a;
    }
}
