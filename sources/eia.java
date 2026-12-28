// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class eia {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final dn4 a;
    public final mn4 b;
    public final hja c;
    public final d84 d;
    public final hz2 e;

    public eia(dn4 dn4Var, mn4 mn4Var, hja hjaVar, d84 d84Var, hz2 hz2Var) {
        dn4Var.getClass();
        mn4Var.getClass();
        hjaVar.getClass();
        d84Var.getClass();
        hz2Var.getClass();
        this.a = dn4Var;
        this.b = mn4Var;
        this.c = hjaVar;
        this.d = d84Var;
        this.e = hz2Var;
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
    public final Object a(vy2 vy2Var) {
        dia diaVar;
        int i;
        Collection values;
        Iterator it;
        if (vy2Var instanceof dia) {
            diaVar = (dia) vy2Var;
            int i2 = diaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                diaVar.c = i2 - TLObject.FLAG_31;
                Object obj = diaVar.a;
                i = diaVar.c;
                hja hjaVar = this.c;
                qz2 qz2Var = qz2.a;
                if (i != 0) {
                    gwh.b(obj);
                    go4 go4Var = go4.a;
                    diaVar.c = 1;
                    obj = go4Var.b(diaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        gwh.b(obj);
                        Boolean b = hjaVar.a.b();
                        if (!((b == null && (b = hjaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= hjaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    gwh.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((o03) it.next()).a.a()) {
                            diaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        diaVar = new dia(this, vy2Var);
        Object obj2 = diaVar.a;
        i = diaVar.c;
        hja hjaVar2 = this.c;
        qz2 qz2Var2 = qz2.a;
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
