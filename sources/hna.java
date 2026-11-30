// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hna {
    public final i83 a;
    public final ina b;
    public final Context c;
    public final String d;
    public final qkb e;
    public final LinkedHashSet f;

    public hna(Context context, String str, Set set, i83 i83Var, ina inaVar) {
        set.getClass();
        jn8 jn8Var = new jn8((byte) 1, context, str);
        this.a = i83Var;
        this.b = inaVar;
        this.c = context;
        this.d = str;
        this.e = new qkb(jn8Var);
        this.f = set == kna.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, lx2 lx2Var) {
        gna gnaVar;
        Object obj2;
        int i;
        if (lx2Var instanceof gna) {
            gnaVar = (gna) lx2Var;
            int i2 = gnaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                gnaVar.d = i2 - TLObject.FLAG_31;
                obj2 = gnaVar.b;
                i = gnaVar.d;
                boolean z = true;
                if (i != 0) {
                    e2f.b(obj2);
                    gnaVar.a = this;
                    gnaVar.d = 1;
                    obj2 = this.a.invoke(obj, gnaVar);
                    gy2 gy2Var = gy2.a;
                    if (obj2 == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = gnaVar.a;
                    e2f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                qkb qkbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) qkbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) qkbVar.getValue()).getAll();
                all.getClass();
            }
        }
        gnaVar = new gna(this, lx2Var);
        obj2 = gnaVar.b;
        i = gnaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
