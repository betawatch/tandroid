// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class a2b {
    public final tc3 a;
    public final b2b b;
    public final Context c;
    public final String d;
    public final w0c e;
    public final LinkedHashSet f;

    public a2b(Context context, String str, Set set, tc3 tc3Var, b2b b2bVar) {
        set.getClass();
        w09 w09Var = new w09((byte) 1, context, str);
        this.a = tc3Var;
        this.b = b2bVar;
        this.c = context;
        this.d = str;
        this.e = new w0c(w09Var);
        this.f = set == d2b.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, q13 q13Var) {
        z1b z1bVar;
        Object obj2;
        int i;
        if (q13Var instanceof z1b) {
            z1bVar = (z1b) q13Var;
            int i2 = z1bVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                z1bVar.d = i2 - TLObject.FLAG_31;
                obj2 = z1bVar.b;
                i = z1bVar.d;
                boolean z = true;
                if (i != 0) {
                    q5h.b(obj2);
                    z1bVar.a = this;
                    z1bVar.d = 1;
                    obj2 = this.a.invoke(obj, z1bVar);
                    l23 l23Var = l23.a;
                    if (obj2 == l23Var) {
                        return l23Var;
                    }
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = z1bVar.a;
                    q5h.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                w0c w0cVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) w0cVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) w0cVar.getValue()).getAll();
                all.getClass();
            }
        }
        z1bVar = new z1b(this, q13Var);
        obj2 = z1bVar.b;
        i = z1bVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
