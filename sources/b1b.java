// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b1b {
    public final sc3 a;
    public final c1b b;
    public final Context c;
    public final String d;
    public final pzb e;
    public final LinkedHashSet f;

    public b1b(Context context, String str, Set set, sc3 sc3Var, c1b c1bVar) {
        set.getClass();
        wz8 wz8Var = new wz8((byte) 1, context, str);
        this.a = sc3Var;
        this.b = c1bVar;
        this.c = context;
        this.d = str;
        this.e = new pzb(wz8Var);
        this.f = set == e1b.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, p13 p13Var) {
        a1b a1bVar;
        Object obj2;
        int i;
        if (p13Var instanceof a1b) {
            a1bVar = (a1b) p13Var;
            int i2 = a1bVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                a1bVar.d = i2 - TLObject.FLAG_31;
                obj2 = a1bVar.b;
                i = a1bVar.d;
                boolean z = true;
                if (i != 0) {
                    c4h.b(obj2);
                    a1bVar.a = this;
                    a1bVar.d = 1;
                    obj2 = this.a.invoke(obj, a1bVar);
                    k23 k23Var = k23.a;
                    if (obj2 == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = a1bVar.a;
                    c4h.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                pzb pzbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) pzbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) pzbVar.getValue()).getAll();
                all.getClass();
            }
        }
        a1bVar = new a1b(this, p13Var);
        obj2 = a1bVar.b;
        i = a1bVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
