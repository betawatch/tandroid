// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rca {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final oj4 a;
    public final xj4 b;
    public final uda c;
    public final c64 d;
    public final sy2 e;

    public rca(oj4 oj4Var, xj4 xj4Var, uda udaVar, c64 c64Var, sy2 sy2Var) {
        oj4Var.getClass();
        xj4Var.getClass();
        udaVar.getClass();
        c64Var.getClass();
        sy2Var.getClass();
        this.a = oj4Var;
        this.b = xj4Var;
        this.c = udaVar;
        this.d = c64Var;
        this.e = sy2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0079, code lost:
    
        if (r6.b(r0) == r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0044, code lost:
    
        if (r7 != r5) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(gy2 gy2Var) {
        qca qcaVar;
        int i;
        Collection values;
        Iterator it;
        if (gy2Var instanceof qca) {
            qcaVar = (qca) gy2Var;
            int i2 = qcaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qcaVar.c = i2 - TLObject.FLAG_31;
                Object obj = qcaVar.a;
                i = qcaVar.c;
                uda udaVar = this.c;
                bz2 bz2Var = bz2.a;
                if (i != 0) {
                    w0f.b(obj);
                    sk4 sk4Var = sk4.a;
                    qcaVar.c = 1;
                    obj = sk4Var.b(qcaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w0f.b(obj);
                        Boolean b = udaVar.a.b();
                        if (!((b == null && (b = udaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= udaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    w0f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((zz2) it.next()).a.a()) {
                            qcaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        qcaVar = new qca(this, gy2Var);
        Object obj2 = qcaVar.a;
        i = qcaVar.c;
        uda udaVar2 = this.c;
        bz2 bz2Var2 = bz2.a;
        if (i != 0) {
        }
        values = ((Map) obj2).values();
        if (values instanceof Collection) {
        }
        it = values.iterator();
        while (it.hasNext()) {
        }
        Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
        return Boolean.FALSE;
    }
}
