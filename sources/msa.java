// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class msa {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final yq4 a;
    public final hr4 b;
    public final rta c;
    public final tb4 d;
    public final c23 e;

    public msa(yq4 yq4Var, hr4 hr4Var, rta rtaVar, tb4 tb4Var, c23 c23Var) {
        yq4Var.getClass();
        hr4Var.getClass();
        rtaVar.getClass();
        tb4Var.getClass();
        c23Var.getClass();
        this.a = yq4Var;
        this.b = hr4Var;
        this.c = rtaVar;
        this.d = tb4Var;
        this.e = c23Var;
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
    public final Object a(q13 q13Var) {
        lsa lsaVar;
        int i;
        Collection values;
        Iterator it;
        if (q13Var instanceof lsa) {
            lsaVar = (lsa) q13Var;
            int i2 = lsaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                lsaVar.c = i2 - TLObject.FLAG_31;
                Object obj = lsaVar.a;
                i = lsaVar.c;
                rta rtaVar = this.c;
                l23 l23Var = l23.a;
                if (i != 0) {
                    q5h.b(obj);
                    cs4 cs4Var = cs4.a;
                    lsaVar.c = 1;
                    obj = cs4Var.b(lsaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        q5h.b(obj);
                        Boolean b = rtaVar.a.b();
                        if (!((b == null && (b = rtaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= rtaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    q5h.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((j33) it.next()).a.a()) {
                            lsaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        lsaVar = new lsa(this, q13Var);
        Object obj2 = lsaVar.a;
        i = lsaVar.c;
        rta rtaVar2 = this.c;
        l23 l23Var2 = l23.a;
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
