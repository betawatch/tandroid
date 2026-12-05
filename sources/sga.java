// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sga {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final ml4 a;
    public final vl4 b;
    public final vha c;
    public final z64 d;
    public final jz2 e;

    public sga(ml4 ml4Var, vl4 vl4Var, vha vhaVar, z64 z64Var, jz2 jz2Var) {
        ml4Var.getClass();
        vl4Var.getClass();
        vhaVar.getClass();
        z64Var.getClass();
        jz2Var.getClass();
        this.a = ml4Var;
        this.b = vl4Var;
        this.c = vhaVar;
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
        rga rgaVar;
        int i;
        Collection values;
        Iterator it;
        if (xy2Var instanceof rga) {
            rgaVar = (rga) xy2Var;
            int i2 = rgaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                rgaVar.c = i2 - TLObject.FLAG_31;
                Object obj = rgaVar.a;
                i = rgaVar.c;
                vha vhaVar = this.c;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    e6f.b(obj);
                    qm4 qm4Var = qm4.a;
                    rgaVar.c = 1;
                    obj = qm4Var.b(rgaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e6f.b(obj);
                        Boolean b = vhaVar.a.b();
                        if (!((b == null && (b = vhaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= vhaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    e6f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((q03) it.next()).a.a()) {
                            rgaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        rgaVar = new rga(this, xy2Var);
        Object obj2 = rgaVar.a;
        i = rgaVar.c;
        vha vhaVar2 = this.c;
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
