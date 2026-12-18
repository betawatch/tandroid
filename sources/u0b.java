// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u0b {
    public final xb3 a;
    public final v0b b;
    public final Context c;
    public final String d;
    public final bzb e;
    public final LinkedHashSet f;

    public u0b(Context context, String str, Set set, xb3 xb3Var, v0b v0bVar) {
        set.getClass();
        mz8 mz8Var = new mz8((byte) 1, context, str);
        this.a = xb3Var;
        this.b = v0bVar;
        this.c = context;
        this.d = str;
        this.e = new bzb(mz8Var);
        this.f = set == x0b.a ? null : new LinkedHashSet(set);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (r4.isEmpty() == false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, w03 w03Var) {
        t0b t0bVar;
        Object obj2;
        int i;
        if (w03Var instanceof t0b) {
            t0bVar = (t0b) w03Var;
            int i2 = t0bVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                t0bVar.d = i2 - TLObject.FLAG_31;
                obj2 = t0bVar.b;
                i = t0bVar.d;
                boolean z = true;
                if (i != 0) {
                    wjf.b(obj2);
                    t0bVar.a = this;
                    t0bVar.d = 1;
                    obj2 = this.a.invoke(obj, t0bVar);
                    r13 r13Var = r13.a;
                    if (obj2 == r13Var) {
                        return r13Var;
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = t0bVar.a;
                    wjf.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                bzb bzbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) bzbVar.getValue();
                    if (!linkedHashSet.isEmpty()) {
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            if (sharedPreferences.contains((String) it.next())) {
                                break;
                            }
                        }
                    }
                    z = false;
                    return Boolean.valueOf(z);
                }
                Map<String, ?> all = ((SharedPreferences) bzbVar.getValue()).getAll();
                all.getClass();
            }
        }
        t0bVar = new t0b(this, w03Var);
        obj2 = t0bVar.b;
        i = t0bVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
