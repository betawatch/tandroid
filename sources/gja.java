// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gja {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final jm4 a;
    public final sm4 b;
    public final kka c;
    public final x74 d;
    public final d03 e;

    public gja(jm4 jm4Var, sm4 sm4Var, kka kkaVar, x74 x74Var, d03 d03Var) {
        jm4Var.getClass();
        sm4Var.getClass();
        kkaVar.getClass();
        x74Var.getClass();
        d03Var.getClass();
        this.a = jm4Var;
        this.b = sm4Var;
        this.c = kkaVar;
        this.d = x74Var;
        this.e = d03Var;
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
    public final Object a(rz2 rz2Var) {
        fja fjaVar;
        int i;
        Collection values;
        Iterator it;
        if (rz2Var instanceof fja) {
            fjaVar = (fja) rz2Var;
            int i2 = fjaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fjaVar.c = i2 - TLObject.FLAG_31;
                Object obj = fjaVar.a;
                i = fjaVar.c;
                kka kkaVar = this.c;
                m03 m03Var = m03.a;
                if (i != 0) {
                    e9f.b(obj);
                    mn4 mn4Var = mn4.a;
                    fjaVar.c = 1;
                    obj = mn4Var.b(fjaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            vrb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e9f.b(obj);
                        Boolean b = kkaVar.a.b();
                        if (!((b == null && (b = kkaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= kkaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    e9f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((k13) it.next()).a.a()) {
                            fjaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        fjaVar = new fja(this, rz2Var);
        Object obj2 = fjaVar.a;
        i = fjaVar.c;
        kka kkaVar2 = this.c;
        m03 m03Var2 = m03.a;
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
