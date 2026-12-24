// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class usa {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final hr4 a;
    public final qr4 b;
    public final yta c;
    public final zb4 d;
    public final k23 e;

    public usa(hr4 hr4Var, qr4 qr4Var, yta ytaVar, zb4 zb4Var, k23 k23Var) {
        hr4Var.getClass();
        qr4Var.getClass();
        ytaVar.getClass();
        zb4Var.getClass();
        k23Var.getClass();
        this.a = hr4Var;
        this.b = qr4Var;
        this.c = ytaVar;
        this.d = zb4Var;
        this.e = k23Var;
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
    public final Object a(y13 y13Var) {
        tsa tsaVar;
        int i;
        Collection values;
        Iterator it;
        if (y13Var instanceof tsa) {
            tsaVar = (tsa) y13Var;
            int i2 = tsaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                tsaVar.c = i2 - TLObject.FLAG_31;
                Object obj = tsaVar.a;
                i = tsaVar.c;
                yta ytaVar = this.c;
                t23 t23Var = t23.a;
                if (i != 0) {
                    jmf.b(obj);
                    ks4 ks4Var = ks4.a;
                    tsaVar.c = 1;
                    obj = ks4Var.b(tsaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jmf.b(obj);
                        Boolean b = ytaVar.a.b();
                        if (!((b == null && (b = ytaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= ytaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    jmf.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((r33) it.next()).a.a()) {
                            tsaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        tsaVar = new tsa(this, y13Var);
        Object obj2 = tsaVar.a;
        i = tsaVar.c;
        yta ytaVar2 = this.c;
        t23 t23Var2 = t23.a;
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
