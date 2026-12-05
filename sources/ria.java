// default package

import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ria {
    public final fzb a;
    public final n93 b;
    public final AtomicReference c;

    public ria(jz2 jz2Var, fzb fzbVar, n93 n93Var) {
        jz2Var.getClass();
        fzbVar.getClass();
        n93Var.getClass();
        this.a = fzbVar;
        this.b = n93Var;
        this.c = new AtomicReference();
        z2e.b(wme.a(jz2Var), new pia(this, null, (byte) 0));
    }

    public final fga a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = u2e.a(new pia(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (fga) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return fzb.a().c - l.longValue() >= ((long) num.intValue());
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
    public final Object c(fga fgaVar, xy2 xy2Var) {
        qia qiaVar;
        int i;
        if (xy2Var instanceof qia) {
            qiaVar = (qia) xy2Var;
            int i2 = qiaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qiaVar.c = i2 - TLObject.FLAG_31;
                Object obj = qiaVar.a;
                i = qiaVar.c;
                if (i != 0) {
                    e6f.b(obj);
                    n93 n93Var = this.b;
                    u93 u93Var = new u93(fgaVar, null);
                    qiaVar.c = 1;
                    Object a = n93Var.a(u93Var, qiaVar);
                    sz2 sz2Var = sz2.a;
                    if (a == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6f.b(obj);
                }
                return vgc.a;
            }
        }
        qiaVar = new qia(this, xy2Var);
        Object obj2 = qiaVar.a;
        i = qiaVar.c;
        if (i != 0) {
        }
        return vgc.a;
    }
}
