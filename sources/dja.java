// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dja {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final im4 a;
    public final rm4 b;
    public final hka c;
    public final w74 d;
    public final d03 e;

    public dja(im4 im4Var, rm4 rm4Var, hka hkaVar, w74 w74Var, d03 d03Var) {
        im4Var.getClass();
        rm4Var.getClass();
        hkaVar.getClass();
        w74Var.getClass();
        d03Var.getClass();
        this.a = im4Var;
        this.b = rm4Var;
        this.c = hkaVar;
        this.d = w74Var;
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
        cja cjaVar;
        int i;
        Collection values;
        Iterator it;
        if (rz2Var instanceof cja) {
            cjaVar = (cja) rz2Var;
            int i2 = cjaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                cjaVar.c = i2 - TLObject.FLAG_31;
                Object obj = cjaVar.a;
                i = cjaVar.c;
                hka hkaVar = this.c;
                m03 m03Var = m03.a;
                if (i != 0) {
                    a9f.b(obj);
                    ln4 ln4Var = ln4.a;
                    cjaVar.c = 1;
                    obj = ln4Var.b(cjaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        a9f.b(obj);
                        Boolean b = hkaVar.a.b();
                        if (!((b == null && (b = hkaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= hkaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    a9f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((k13) it.next()).a.a()) {
                            cjaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        cjaVar = new cja(this, rz2Var);
        Object obj2 = cjaVar.a;
        i = cjaVar.c;
        hka hkaVar2 = this.c;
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
