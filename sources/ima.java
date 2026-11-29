// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ima {
    public final e93 a;
    public final jma b;
    public final Context c;
    public final String d;
    public final tjb e;
    public final LinkedHashSet f;

    public ima(Context context, String str, Set set, e93 e93Var, jma jmaVar) {
        set.getClass();
        km8 km8Var = new km8((byte) 1, context, str);
        this.a = e93Var;
        this.b = jmaVar;
        this.c = context;
        this.d = str;
        this.e = new tjb(km8Var);
        this.f = set == lma.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, gy2 gy2Var) {
        hma hmaVar;
        Object obj2;
        int i;
        if (gy2Var instanceof hma) {
            hmaVar = (hma) gy2Var;
            int i2 = hmaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hmaVar.d = i2 - TLObject.FLAG_31;
                obj2 = hmaVar.b;
                i = hmaVar.d;
                boolean z = true;
                if (i != 0) {
                    w0f.b(obj2);
                    hmaVar.a = this;
                    hmaVar.d = 1;
                    obj2 = this.a.invoke(obj, hmaVar);
                    bz2 bz2Var = bz2.a;
                    if (obj2 == bz2Var) {
                        return bz2Var;
                    }
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = hmaVar.a;
                    w0f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                tjb tjbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) tjbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) tjbVar.getValue()).getAll();
                all.getClass();
            }
        }
        hmaVar = new hma(this, gy2Var);
        obj2 = hmaVar.b;
        i = hmaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
