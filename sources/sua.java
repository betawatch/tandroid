// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class sua {
    public final ma3 a;
    public final tua b;
    public final Context c;
    public final String d;
    public final gtb e;
    public final LinkedHashSet f;

    public sua(Context context, String str, Set set, ma3 ma3Var, tua tuaVar) {
        set.getClass();
        lu8 lu8Var = new lu8((byte) 1, context, str);
        this.a = ma3Var;
        this.b = tuaVar;
        this.c = context;
        this.d = str;
        this.e = new gtb(lu8Var);
        this.f = set == vua.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, oz2 oz2Var) {
        rua ruaVar;
        Object obj2;
        int i;
        if (oz2Var instanceof rua) {
            ruaVar = (rua) oz2Var;
            int i2 = ruaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ruaVar.d = i2 - TLObject.FLAG_31;
                obj2 = ruaVar.b;
                i = ruaVar.d;
                boolean z = true;
                if (i != 0) {
                    jcf.b(obj2);
                    ruaVar.a = this;
                    ruaVar.d = 1;
                    obj2 = this.a.invoke(obj, ruaVar);
                    j03 j03Var = j03.a;
                    if (obj2 == j03Var) {
                        return j03Var;
                    }
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = ruaVar.a;
                    jcf.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                gtb gtbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) gtbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) gtbVar.getValue()).getAll();
                all.getClass();
            }
        }
        ruaVar = new rua(this, oz2Var);
        obj2 = ruaVar.b;
        i = ruaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
