// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class i2b {
    public final bd3 a;
    public final j2b b;
    public final Context c;
    public final String d;
    public final d1c e;
    public final LinkedHashSet f;

    public i2b(Context context, String str, Set set, bd3 bd3Var, j2b j2bVar) {
        set.getClass();
        z09 z09Var = new z09((byte) 1, context, str);
        this.a = bd3Var;
        this.b = j2bVar;
        this.c = context;
        this.d = str;
        this.e = new d1c(z09Var);
        this.f = set == l2b.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, y13 y13Var) {
        h2b h2bVar;
        Object obj2;
        int i;
        if (y13Var instanceof h2b) {
            h2bVar = (h2b) y13Var;
            int i2 = h2bVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                h2bVar.d = i2 - TLObject.FLAG_31;
                obj2 = h2bVar.b;
                i = h2bVar.d;
                boolean z = true;
                if (i != 0) {
                    jmf.b(obj2);
                    h2bVar.a = this;
                    h2bVar.d = 1;
                    obj2 = this.a.invoke(obj, h2bVar);
                    t23 t23Var = t23.a;
                    if (obj2 == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = h2bVar.a;
                    jmf.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                d1c d1cVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) d1cVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) d1cVar.getValue()).getAll();
                all.getClass();
            }
        }
        h2bVar = new h2b(this, y13Var);
        obj2 = h2bVar.b;
        i = h2bVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
