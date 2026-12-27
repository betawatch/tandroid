// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nra {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final xq4 a;
    public final gr4 b;
    public final rsa c;
    public final sb4 d;
    public final b23 e;

    public nra(xq4 xq4Var, gr4 gr4Var, rsa rsaVar, sb4 sb4Var, b23 b23Var) {
        xq4Var.getClass();
        gr4Var.getClass();
        rsaVar.getClass();
        sb4Var.getClass();
        b23Var.getClass();
        this.a = xq4Var;
        this.b = gr4Var;
        this.c = rsaVar;
        this.d = sb4Var;
        this.e = b23Var;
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
    public final Object a(p13 p13Var) {
        mra mraVar;
        int i;
        Collection values;
        Iterator it;
        if (p13Var instanceof mra) {
            mraVar = (mra) p13Var;
            int i2 = mraVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mraVar.c = i2 - TLObject.FLAG_31;
                Object obj = mraVar.a;
                i = mraVar.c;
                rsa rsaVar = this.c;
                k23 k23Var = k23.a;
                if (i != 0) {
                    c4h.b(obj);
                    bs4 bs4Var = bs4.a;
                    mraVar.c = 1;
                    obj = bs4Var.b(mraVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c4h.b(obj);
                        Boolean b = rsaVar.a.b();
                        if (!((b == null && (b = rsaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= rsaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    c4h.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((i33) it.next()).a.a()) {
                            mraVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        mraVar = new mra(this, p13Var);
        Object obj2 = mraVar.a;
        i = mraVar.c;
        rsa rsaVar2 = this.c;
        k23 k23Var2 = k23.a;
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
