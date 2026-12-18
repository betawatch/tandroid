// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dra {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final aq4 a;
    public final jq4 b;
    public final gsa c;
    public final sa4 d;
    public final i13 e;

    public dra(aq4 aq4Var, jq4 jq4Var, gsa gsaVar, sa4 sa4Var, i13 i13Var) {
        aq4Var.getClass();
        jq4Var.getClass();
        gsaVar.getClass();
        sa4Var.getClass();
        i13Var.getClass();
        this.a = aq4Var;
        this.b = jq4Var;
        this.c = gsaVar;
        this.d = sa4Var;
        this.e = i13Var;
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
    public final Object a(w03 w03Var) {
        cra craVar;
        int i;
        Collection values;
        Iterator it;
        if (w03Var instanceof cra) {
            craVar = (cra) w03Var;
            int i2 = craVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                craVar.c = i2 - TLObject.FLAG_31;
                Object obj = craVar.a;
                i = craVar.c;
                gsa gsaVar = this.c;
                r13 r13Var = r13.a;
                if (i != 0) {
                    wjf.b(obj);
                    er4 er4Var = er4.a;
                    craVar.c = 1;
                    obj = er4Var.b(craVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wjf.b(obj);
                        Boolean b = gsaVar.a.b();
                        if (!((b == null && (b = gsaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= gsaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    wjf.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((p23) it.next()).a.a()) {
                            craVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        craVar = new cra(this, w03Var);
        Object obj2 = craVar.a;
        i = craVar.c;
        gsa gsaVar2 = this.c;
        r13 r13Var2 = r13.a;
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
