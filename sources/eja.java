// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class eja {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final jm4 a;
    public final sm4 b;
    public final ika c;
    public final x74 d;
    public final d03 e;

    public eja(jm4 jm4Var, sm4 sm4Var, ika ikaVar, x74 x74Var, d03 d03Var) {
        jm4Var.getClass();
        sm4Var.getClass();
        ikaVar.getClass();
        x74Var.getClass();
        d03Var.getClass();
        this.a = jm4Var;
        this.b = sm4Var;
        this.c = ikaVar;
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
        dja djaVar;
        int i;
        Collection values;
        Iterator it;
        if (rz2Var instanceof dja) {
            djaVar = (dja) rz2Var;
            int i2 = djaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                djaVar.c = i2 - TLObject.FLAG_31;
                Object obj = djaVar.a;
                i = djaVar.c;
                ika ikaVar = this.c;
                m03 m03Var = m03.a;
                if (i != 0) {
                    c9f.b(obj);
                    mn4 mn4Var = mn4.a;
                    djaVar.c = 1;
                    obj = mn4Var.b(djaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c9f.b(obj);
                        Boolean b = ikaVar.a.b();
                        if (!((b == null && (b = ikaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= ikaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    c9f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((k13) it.next()).a.a()) {
                            djaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        djaVar = new dja(this, rz2Var);
        Object obj2 = djaVar.a;
        i = djaVar.c;
        ika ikaVar2 = this.c;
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
