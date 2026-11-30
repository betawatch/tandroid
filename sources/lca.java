// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lca {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final gj4 a;
    public final oj4 b;
    public final oda c;
    public final g54 d;
    public final vx2 e;

    public lca(gj4 gj4Var, oj4 oj4Var, oda odaVar, g54 g54Var, vx2 vx2Var) {
        gj4Var.getClass();
        oj4Var.getClass();
        odaVar.getClass();
        g54Var.getClass();
        vx2Var.getClass();
        this.a = gj4Var;
        this.b = oj4Var;
        this.c = odaVar;
        this.d = g54Var;
        this.e = vx2Var;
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
    public final Object a(jx2 jx2Var) {
        kca kcaVar;
        int i;
        Collection values;
        Iterator it;
        if (jx2Var instanceof kca) {
            kcaVar = (kca) jx2Var;
            int i2 = kcaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                kcaVar.c = i2 - TLObject.FLAG_31;
                Object obj = kcaVar.a;
                i = kcaVar.c;
                oda odaVar = this.c;
                ey2 ey2Var = ey2.a;
                if (i != 0) {
                    k0f.b(obj);
                    kk4 kk4Var = kk4.a;
                    kcaVar.c = 1;
                    obj = kk4Var.b(kcaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k0f.b(obj);
                        Boolean b = odaVar.a.b();
                        if (!((b == null && (b = odaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= odaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    k0f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((cz2) it.next()).a.a()) {
                            kcaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        kcaVar = new kca(this, jx2Var);
        Object obj2 = kcaVar.a;
        i = kcaVar.c;
        oda odaVar2 = this.c;
        ey2 ey2Var2 = ey2.a;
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
