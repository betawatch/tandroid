// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class aja {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final gm4 a;
    public final pm4 b;
    public final eka c;
    public final u74 d;
    public final d03 e;

    public aja(gm4 gm4Var, pm4 pm4Var, eka ekaVar, u74 u74Var, d03 d03Var) {
        gm4Var.getClass();
        pm4Var.getClass();
        ekaVar.getClass();
        u74Var.getClass();
        d03Var.getClass();
        this.a = gm4Var;
        this.b = pm4Var;
        this.c = ekaVar;
        this.d = u74Var;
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
        zia ziaVar;
        int i;
        Collection values;
        Iterator it;
        if (rz2Var instanceof zia) {
            ziaVar = (zia) rz2Var;
            int i2 = ziaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ziaVar.c = i2 - TLObject.FLAG_31;
                Object obj = ziaVar.a;
                i = ziaVar.c;
                eka ekaVar = this.c;
                m03 m03Var = m03.a;
                if (i != 0) {
                    q8f.b(obj);
                    jn4 jn4Var = jn4.a;
                    ziaVar.c = 1;
                    obj = jn4Var.b(ziaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        q8f.b(obj);
                        Boolean b = ekaVar.a.b();
                        if (!((b == null && (b = ekaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= ekaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    q8f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((k13) it.next()).a.a()) {
                            ziaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        ziaVar = new zia(this, rz2Var);
        Object obj2 = ziaVar.a;
        i = ziaVar.c;
        eka ekaVar2 = this.c;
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
