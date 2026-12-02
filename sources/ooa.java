// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ooa {
    public final c93 a;
    public final poa b;
    public final Context c;
    public final String d;
    public final wlb e;
    public final LinkedHashSet f;

    public ooa(Context context, String str, Set set, c93 c93Var, poa poaVar) {
        set.getClass();
        po8 po8Var = new po8((byte) 1, context, str);
        this.a = c93Var;
        this.b = poaVar;
        this.c = context;
        this.d = str;
        this.e = new wlb(po8Var);
        this.f = set == roa.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, ey2 ey2Var) {
        noa noaVar;
        Object obj2;
        int i;
        if (ey2Var instanceof noa) {
            noaVar = (noa) ey2Var;
            int i2 = noaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                noaVar.d = i2 - TLObject.FLAG_31;
                obj2 = noaVar.b;
                i = noaVar.d;
                boolean z = true;
                if (i != 0) {
                    m3f.b(obj2);
                    noaVar.a = this;
                    noaVar.d = 1;
                    obj2 = this.a.invoke(obj, noaVar);
                    zy2 zy2Var = zy2.a;
                    if (obj2 == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = noaVar.a;
                    m3f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                wlb wlbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) wlbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) wlbVar.getValue()).getAll();
                all.getClass();
            }
        }
        noaVar = new noa(this, ey2Var);
        obj2 = noaVar.b;
        i = noaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
