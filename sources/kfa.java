// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kfa {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final bl4 a;
    public final kl4 b;
    public final nga c;
    public final z64 d;
    public final jz2 e;

    public kfa(bl4 bl4Var, kl4 kl4Var, nga ngaVar, z64 z64Var, jz2 jz2Var) {
        bl4Var.getClass();
        kl4Var.getClass();
        ngaVar.getClass();
        z64Var.getClass();
        jz2Var.getClass();
        this.a = bl4Var;
        this.b = kl4Var;
        this.c = ngaVar;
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
        jfa jfaVar;
        int i;
        Collection values;
        Iterator it;
        if (xy2Var instanceof jfa) {
            jfaVar = (jfa) xy2Var;
            int i2 = jfaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jfaVar.c = i2 - TLObject.FLAG_31;
                Object obj = jfaVar.a;
                i = jfaVar.c;
                nga ngaVar = this.c;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    j4f.b(obj);
                    gm4 gm4Var = gm4.a;
                    jfaVar.c = 1;
                    obj = gm4Var.b(jfaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j4f.b(obj);
                        Boolean b = ngaVar.a.b();
                        if (!((b == null && (b = ngaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= ngaVar.a()) {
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
                        if (((q03) it.next()).a.a()) {
                            jfaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        jfaVar = new jfa(this, xy2Var);
        Object obj2 = jfaVar.a;
        i = jfaVar.c;
        nga ngaVar2 = this.c;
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
