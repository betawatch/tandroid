// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class noa {
    public final c93 a;
    public final ooa b;
    public final Context c;
    public final String d;
    public final vlb e;
    public final LinkedHashSet f;

    public noa(Context context, String str, Set set, c93 c93Var, ooa ooaVar) {
        set.getClass();
        oo8 oo8Var = new oo8((byte) 1, context, str);
        this.a = c93Var;
        this.b = ooaVar;
        this.c = context;
        this.d = str;
        this.e = new vlb(oo8Var);
        this.f = set == qoa.a ? null : new LinkedHashSet(set);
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
        moa moaVar;
        Object obj2;
        int i;
        if (ey2Var instanceof moa) {
            moaVar = (moa) ey2Var;
            int i2 = moaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                moaVar.d = i2 - TLObject.FLAG_31;
                obj2 = moaVar.b;
                i = moaVar.d;
                boolean z = true;
                if (i != 0) {
                    l3f.b(obj2);
                    moaVar.a = this;
                    moaVar.d = 1;
                    obj2 = this.a.invoke(obj, moaVar);
                    zy2 zy2Var = zy2.a;
                    if (obj2 == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (i != 1) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = moaVar.a;
                    l3f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                vlb vlbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) vlbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) vlbVar.getValue()).getAll();
                all.getClass();
            }
        }
        moaVar = new moa(this, ey2Var);
        obj2 = moaVar.b;
        i = moaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
