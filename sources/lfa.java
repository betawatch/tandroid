// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class lfa {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final cl4 a;
    public final ll4 b;
    public final oga c;
    public final a74 d;
    public final kz2 e;

    public lfa(cl4 cl4Var, ll4 ll4Var, oga ogaVar, a74 a74Var, kz2 kz2Var) {
        cl4Var.getClass();
        ll4Var.getClass();
        ogaVar.getClass();
        a74Var.getClass();
        kz2Var.getClass();
        this.a = cl4Var;
        this.b = ll4Var;
        this.c = ogaVar;
        this.d = a74Var;
        this.e = kz2Var;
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
    public final Object a(yy2 yy2Var) {
        kfa kfaVar;
        int i;
        Collection values;
        Iterator it;
        if (yy2Var instanceof kfa) {
            kfaVar = (kfa) yy2Var;
            int i2 = kfaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                kfaVar.c = i2 - TLObject.FLAG_31;
                Object obj = kfaVar.a;
                i = kfaVar.c;
                oga ogaVar = this.c;
                tz2 tz2Var = tz2.a;
                if (i != 0) {
                    j4f.b(obj);
                    hm4 hm4Var = hm4.a;
                    kfaVar.c = 1;
                    obj = hm4Var.b(kfaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j4f.b(obj);
                        Boolean b = ogaVar.a.b();
                        if (!((b == null && (b = ogaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= ogaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    j4f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((r03) it.next()).a.a()) {
                            kfaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        kfaVar = new kfa(this, yy2Var);
        Object obj2 = kfaVar.a;
        i = kfaVar.c;
        oga ogaVar2 = this.c;
        tz2 tz2Var2 = tz2.a;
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
