// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lfa {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final cl4 a;
    public final ll4 b;
    public final oga c;
    public final z64 d;
    public final jz2 e;

    public lfa(cl4 cl4Var, ll4 ll4Var, oga ogaVar, z64 z64Var, jz2 jz2Var) {
        cl4Var.getClass();
        ll4Var.getClass();
        ogaVar.getClass();
        z64Var.getClass();
        jz2Var.getClass();
        this.a = cl4Var;
        this.b = ll4Var;
        this.c = ogaVar;
        this.d = z64Var;
        this.e = jz2Var;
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
    public final Object a(xy2 xy2Var) {
        kfa kfaVar;
        int i;
        Collection values;
        Iterator it;
        if (xy2Var instanceof kfa) {
            kfaVar = (kfa) xy2Var;
            int i2 = kfaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                kfaVar.c = i2 - TLObject.FLAG_31;
                Object obj = kfaVar.a;
                i = kfaVar.c;
                oga ogaVar = this.c;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    k4f.b(obj);
                    hm4 hm4Var = hm4.a;
                    kfaVar.c = 1;
                    obj = hm4Var.b(kfaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k4f.b(obj);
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
                    k4f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((q03) it.next()).a.a()) {
                            kfaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        kfaVar = new kfa(this, xy2Var);
        Object obj2 = kfaVar.a;
        i = kfaVar.c;
        oga ogaVar2 = this.c;
        sz2 sz2Var2 = sz2.a;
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
