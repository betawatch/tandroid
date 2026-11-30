// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rda {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final mj4 a;
    public final vj4 b;
    public final uea c;
    public final j54 d;
    public final xx2 e;

    public rda(mj4 mj4Var, vj4 vj4Var, uea ueaVar, j54 j54Var, xx2 xx2Var) {
        mj4Var.getClass();
        vj4Var.getClass();
        ueaVar.getClass();
        j54Var.getClass();
        xx2Var.getClass();
        this.a = mj4Var;
        this.b = vj4Var;
        this.c = ueaVar;
        this.d = j54Var;
        this.e = xx2Var;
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
    public final Object a(lx2 lx2Var) {
        qda qdaVar;
        int i;
        Collection values;
        Iterator it;
        if (lx2Var instanceof qda) {
            qdaVar = (qda) lx2Var;
            int i2 = qdaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qdaVar.c = i2 - TLObject.FLAG_31;
                Object obj = qdaVar.a;
                i = qdaVar.c;
                uea ueaVar = this.c;
                gy2 gy2Var = gy2.a;
                if (i != 0) {
                    e2f.b(obj);
                    pk4 pk4Var = pk4.a;
                    qdaVar.c = 1;
                    obj = pk4Var.b(qdaVar);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e2f.b(obj);
                        Boolean b = ueaVar.a.b();
                        if (!((b == null && (b = ueaVar.b.b()) == null) ? true : b.booleanValue())) {
                            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                            return Boolean.FALSE;
                        }
                        if (f <= ueaVar.a()) {
                            return Boolean.TRUE;
                        }
                        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                        return Boolean.FALSE;
                    }
                    e2f.b(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((ez2) it.next()).a.a()) {
                            qdaVar.c = 2;
                        }
                    }
                }
                Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
                return Boolean.FALSE;
            }
        }
        qdaVar = new qda(this, lx2Var);
        Object obj2 = qdaVar.a;
        i = qdaVar.c;
        uea ueaVar2 = this.c;
        gy2 gy2Var2 = gy2.a;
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
