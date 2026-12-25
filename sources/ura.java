// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ura {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final fr4 a;
    public final or4 b;
    public final ysa c;
    public final xb4 d;
    public final i23 e;

    public ura(fr4 fr4Var, or4 or4Var, ysa ysaVar, xb4 xb4Var, i23 i23Var) {
        fr4Var.getClass();
        or4Var.getClass();
        ysaVar.getClass();
        xb4Var.getClass();
        i23Var.getClass();
        this.a = fr4Var;
        this.b = or4Var;
        this.c = ysaVar;
        this.d = xb4Var;
        this.e = i23Var;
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
    public final Object a(w13 w13Var) {
        tra traVar;
        int i;
        Collection values;
        Iterator it;
        if (w13Var instanceof tra) {
            traVar = (tra) w13Var;
            int i2 = traVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                traVar.c = i2 - TLObject.FLAG_31;
                Object obj = traVar.a;
                i = traVar.c;
                ysa ysaVar = this.c;
                r23 r23Var = r23.a;
                if (i != 0) {
                    blf.b(obj);
                    is4 is4Var = is4.a;
                    traVar.c = 1;
                    obj = is4Var.b(traVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        blf.b(obj);
                        Boolean b = ysaVar.a.b();
                        if (!((b == null && (b = ysaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= ysaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    blf.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((p33) it.next()).a.a()) {
                            traVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        traVar = new tra(this, w13Var);
        Object obj2 = traVar.a;
        i = traVar.c;
        ysa ysaVar2 = this.c;
        r23 r23Var2 = r23.a;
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
