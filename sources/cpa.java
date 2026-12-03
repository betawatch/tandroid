// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cpa {
    public final v93 a;
    public final dpa b;
    public final Context c;
    public final String d;
    public final omb e;
    public final LinkedHashSet f;

    public cpa(Context context, String str, Set set, v93 v93Var, dpa dpaVar) {
        set.getClass();
        dp8 dp8Var = new dp8((byte) 1, context, str);
        this.a = v93Var;
        this.b = dpaVar;
        this.c = context;
        this.d = str;
        this.e = new omb(dp8Var);
        this.f = set == fpa.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, xy2 xy2Var) {
        bpa bpaVar;
        Object obj2;
        int i;
        if (xy2Var instanceof bpa) {
            bpaVar = (bpa) xy2Var;
            int i2 = bpaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                bpaVar.d = i2 - TLObject.FLAG_31;
                obj2 = bpaVar.b;
                i = bpaVar.d;
                boolean z = true;
                if (i != 0) {
                    j4f.b(obj2);
                    bpaVar.a = this;
                    bpaVar.d = 1;
                    obj2 = this.a.invoke(obj, bpaVar);
                    sz2 sz2Var = sz2.a;
                    if (obj2 == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = bpaVar.a;
                    j4f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                omb ombVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) ombVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) ombVar.getValue()).getAll();
                all.getClass();
            }
        }
        bpaVar = new bpa(this, xy2Var);
        obj2 = bpaVar.b;
        i = bpaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
