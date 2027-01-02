// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class d9a {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final xi4 a;
    public final gj4 b;
    public final faa c;
    public final m44 d;
    public final uw2 e;

    public d9a(xi4 xi4Var, gj4 gj4Var, faa faaVar, m44 m44Var, uw2 uw2Var) {
        xi4Var.getClass();
        gj4Var.getClass();
        faaVar.getClass();
        m44Var.getClass();
        uw2Var.getClass();
        this.a = xi4Var;
        this.b = gj4Var;
        this.c = faaVar;
        this.d = m44Var;
        this.e = uw2Var;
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
    public final Object a(jw2 jw2Var) {
        c9a c9aVar;
        int i;
        Collection values;
        Iterator it;
        if (jw2Var instanceof c9a) {
            c9aVar = (c9a) jw2Var;
            int i2 = c9aVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                c9aVar.c = i2 - TLObject.FLAG_31;
                Object obj = c9aVar.a;
                i = c9aVar.c;
                faa faaVar = this.c;
                dx2 dx2Var = dx2.a;
                if (i != 0) {
                    d8i.b(obj);
                    bk4 bk4Var = bk4.a;
                    c9aVar.c = 1;
                    obj = bk4Var.b(c9aVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d8i.b(obj);
                        Boolean b = faaVar.a.b();
                        if (!((b == null && (b = faaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= faaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    d8i.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((by2) it.next()).a.a()) {
                            c9aVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        c9aVar = new c9a(this, jw2Var);
        Object obj2 = c9aVar.a;
        i = c9aVar.c;
        faa faaVar2 = this.c;
        dx2 dx2Var2 = dx2.a;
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
