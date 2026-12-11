// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qha {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final sl4 a;
    public final bm4 b;
    public final uia c;
    public final g74 d;
    public final qz2 e;

    public qha(sl4 sl4Var, bm4 bm4Var, uia uiaVar, g74 g74Var, qz2 qz2Var) {
        sl4Var.getClass();
        bm4Var.getClass();
        uiaVar.getClass();
        g74Var.getClass();
        qz2Var.getClass();
        this.a = sl4Var;
        this.b = bm4Var;
        this.c = uiaVar;
        this.d = g74Var;
        this.e = qz2Var;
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
    public final Object a(ez2 ez2Var) {
        pha phaVar;
        int i;
        Collection values;
        Iterator it;
        if (ez2Var instanceof pha) {
            phaVar = (pha) ez2Var;
            int i2 = phaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                phaVar.c = i2 - TLObject.FLAG_31;
                Object obj = phaVar.a;
                i = phaVar.c;
                uia uiaVar = this.c;
                zz2 zz2Var = zz2.a;
                if (i != 0) {
                    w6f.b(obj);
                    vm4 vm4Var = vm4.a;
                    phaVar.c = 1;
                    obj = vm4Var.b(phaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w6f.b(obj);
                        Boolean b = uiaVar.a.b();
                        if (!((b == null && (b = uiaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= uiaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    w6f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((x03) it.next()).a.a()) {
                            phaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        phaVar = new pha(this, ez2Var);
        Object obj2 = phaVar.a;
        i = phaVar.c;
        uia uiaVar2 = this.c;
        zz2 zz2Var2 = zz2.a;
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
