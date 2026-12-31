// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qda {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final rk4 a;
    public final al4 b;
    public final rea c;
    public final d64 d;
    public final ux2 e;

    public qda(rk4 rk4Var, al4 al4Var, rea reaVar, d64 d64Var, ux2 ux2Var) {
        rk4Var.getClass();
        al4Var.getClass();
        reaVar.getClass();
        d64Var.getClass();
        ux2Var.getClass();
        this.a = rk4Var;
        this.b = al4Var;
        this.c = reaVar;
        this.d = d64Var;
        this.e = ux2Var;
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
    public final Object a(ix2 ix2Var) {
        pda pdaVar;
        int i;
        Collection values;
        Iterator it;
        if (ix2Var instanceof pda) {
            pdaVar = (pda) ix2Var;
            int i2 = pdaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                pdaVar.c = i2 - TLObject.FLAG_31;
                Object obj = pdaVar.a;
                i = pdaVar.c;
                rea reaVar = this.c;
                dy2 dy2Var = dy2.a;
                if (i != 0) {
                    x7i.b(obj);
                    ul4 ul4Var = ul4.a;
                    pdaVar.c = 1;
                    obj = ul4Var.b(pdaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x7i.b(obj);
                        Boolean b = reaVar.a.b();
                        if (!((b == null && (b = reaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= reaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    x7i.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((bz2) it.next()).a.a()) {
                            pdaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        pdaVar = new pda(this, ix2Var);
        Object obj2 = pdaVar.a;
        i = pdaVar.c;
        rea reaVar2 = this.c;
        dy2 dy2Var2 = dy2.a;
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
