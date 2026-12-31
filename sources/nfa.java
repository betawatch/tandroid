// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nfa {
    public final qye a;
    public final a83 b;
    public final AtomicReference c;

    public nfa(ux2 ux2Var, qye qyeVar, a83 a83Var) {
        ux2Var.getClass();
        qyeVar.getClass();
        a83Var.getClass();
        this.a = qyeVar;
        this.b = a83Var;
        this.c = new AtomicReference();
        w4h.b(arh.a(ux2Var), new lfa(this, null, (byte) 0));
    }

    public final dda a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = v4h.a(new lfa(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (dda) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return qye.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(dda ddaVar, ix2 ix2Var) {
        mfa mfaVar;
        int i;
        if (ix2Var instanceof mfa) {
            mfaVar = (mfa) ix2Var;
            int i2 = mfaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mfaVar.c = i2 - TLObject.FLAG_31;
                Object obj = mfaVar.a;
                i = mfaVar.c;
                if (i != 0) {
                    x7i.b(obj);
                    a83 a83Var = this.b;
                    h83 h83Var = new h83(ddaVar, null);
                    mfaVar.c = 1;
                    Object a = a83Var.a(h83Var, mfaVar);
                    dy2 dy2Var = dy2.a;
                    if (a == dy2Var) {
                        return dy2Var;
                    }
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x7i.b(obj);
                }
                return fgf.a;
            }
        }
        mfaVar = new mfa(this, ix2Var);
        Object obj2 = mfaVar.a;
        i = mfaVar.c;
        if (i != 0) {
        }
        return fgf.a;
    }
}
