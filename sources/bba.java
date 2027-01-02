// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bba {
    public final uye a;
    public final w63 b;
    public final AtomicReference c;

    public bba(uw2 uw2Var, uye uyeVar, w63 w63Var) {
        uw2Var.getClass();
        uyeVar.getClass();
        w63Var.getClass();
        this.a = uyeVar;
        this.b = w63Var;
        this.c = new AtomicReference();
        v4h.b(uqh.a(uw2Var), new zaa(this, null, (byte) 0));
    }

    public final q8a a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = p4h.a(new zaa(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (q8a) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return uye.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(q8a q8aVar, jw2 jw2Var) {
        aba abaVar;
        int i;
        if (jw2Var instanceof aba) {
            abaVar = (aba) jw2Var;
            int i2 = abaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                abaVar.c = i2 - TLObject.FLAG_31;
                Object obj = abaVar.a;
                i = abaVar.c;
                if (i != 0) {
                    d8i.b(obj);
                    w63 w63Var = this.b;
                    d73 d73Var = new d73(q8aVar, null);
                    abaVar.c = 1;
                    Object a = w63Var.a(d73Var, abaVar);
                    dx2 dx2Var = dx2.a;
                    if (a == dx2Var) {
                        return dx2Var;
                    }
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d8i.b(obj);
                }
                return egf.a;
            }
        }
        abaVar = new aba(this, jw2Var);
        Object obj2 = abaVar.a;
        i = abaVar.c;
        if (i != 0) {
        }
        return egf.a;
    }
}
