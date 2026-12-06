// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dha {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final ol4 a;
    public final xl4 b;
    public final gia c;
    public final d74 d;
    public final oz2 e;

    public dha(ol4 ol4Var, xl4 xl4Var, gia giaVar, d74 d74Var, oz2 oz2Var) {
        ol4Var.getClass();
        xl4Var.getClass();
        giaVar.getClass();
        d74Var.getClass();
        oz2Var.getClass();
        this.a = ol4Var;
        this.b = xl4Var;
        this.c = giaVar;
        this.d = d74Var;
        this.e = oz2Var;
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
    public final Object a(cz2 cz2Var) {
        cha chaVar;
        int i;
        Collection values;
        Iterator it;
        if (cz2Var instanceof cha) {
            chaVar = (cha) cz2Var;
            int i2 = chaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                chaVar.c = i2 - TLObject.FLAG_31;
                Object obj = chaVar.a;
                i = chaVar.c;
                gia giaVar = this.c;
                xz2 xz2Var = xz2.a;
                if (i != 0) {
                    i6f.b(obj);
                    sm4 sm4Var = sm4.a;
                    chaVar.c = 1;
                    obj = sm4Var.b(chaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i6f.b(obj);
                        Boolean b = giaVar.a.b();
                        if (!((b == null && (b = giaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= giaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    i6f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((v03) it.next()).a.a()) {
                            chaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        chaVar = new cha(this, cz2Var);
        Object obj2 = chaVar.a;
        i = chaVar.c;
        gia giaVar2 = this.c;
        xz2 xz2Var2 = xz2.a;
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
