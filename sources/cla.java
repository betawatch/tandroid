// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cla {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final dm4 a;
    public final lm4 b;
    public final hma c;
    public final u74 d;
    public final a03 e;

    public cla(dm4 dm4Var, lm4 lm4Var, hma hmaVar, u74 u74Var, a03 a03Var) {
        dm4Var.getClass();
        lm4Var.getClass();
        hmaVar.getClass();
        u74Var.getClass();
        a03Var.getClass();
        this.a = dm4Var;
        this.b = lm4Var;
        this.c = hmaVar;
        this.d = u74Var;
        this.e = a03Var;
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
    public final Object a(oz2 oz2Var) {
        bla blaVar;
        int i;
        Collection values;
        Iterator it;
        if (oz2Var instanceof bla) {
            blaVar = (bla) oz2Var;
            int i2 = blaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                blaVar.c = i2 - TLObject.FLAG_31;
                Object obj = blaVar.a;
                i = blaVar.c;
                hma hmaVar = this.c;
                j03 j03Var = j03.a;
                if (i != 0) {
                    icf.b(obj);
                    in4 in4Var = in4.a;
                    blaVar.c = 1;
                    obj = in4Var.b(blaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        icf.b(obj);
                        Boolean b = hmaVar.a.b();
                        if (!((b == null && (b = hmaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= hmaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    icf.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((h13) it.next()).a.a()) {
                            blaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        blaVar = new bla(this, oz2Var);
        Object obj2 = blaVar.a;
        i = blaVar.c;
        hma hmaVar2 = this.c;
        j03 j03Var2 = j03.a;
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
