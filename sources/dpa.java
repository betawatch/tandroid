// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dpa {
    public final v93 a;
    public final epa b;
    public final Context c;
    public final String d;
    public final pmb e;
    public final LinkedHashSet f;

    public dpa(Context context, String str, Set set, v93 v93Var, epa epaVar) {
        set.getClass();
        ep8 ep8Var = new ep8((byte) 1, context, str);
        this.a = v93Var;
        this.b = epaVar;
        this.c = context;
        this.d = str;
        this.e = new pmb(ep8Var);
        this.f = set == gpa.a ? null : new LinkedHashSet(set);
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
        cpa cpaVar;
        Object obj2;
        int i;
        if (xy2Var instanceof cpa) {
            cpaVar = (cpa) xy2Var;
            int i2 = cpaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                cpaVar.d = i2 - TLObject.FLAG_31;
                obj2 = cpaVar.b;
                i = cpaVar.d;
                boolean z = true;
                if (i != 0) {
                    k4f.b(obj2);
                    cpaVar.a = this;
                    cpaVar.d = 1;
                    obj2 = this.a.invoke(obj, cpaVar);
                    sz2 sz2Var = sz2.a;
                    if (obj2 == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = cpaVar.a;
                    k4f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                pmb pmbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) pmbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) pmbVar.getValue()).getAll();
                all.getClass();
            }
        }
        cpaVar = new cpa(this, xy2Var);
        obj2 = cpaVar.b;
        i = cpaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
