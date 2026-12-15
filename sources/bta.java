// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bta {
    public final ra3 a;
    public final cta b;
    public final Context c;
    public final String d;
    public final arb e;
    public final LinkedHashSet f;

    public bta(Context context, String str, Set set, ra3 ra3Var, cta ctaVar) {
        set.getClass();
        vs8 vs8Var = new vs8((byte) 1, context, str);
        this.a = ra3Var;
        this.b = ctaVar;
        this.c = context;
        this.d = str;
        this.e = new arb(vs8Var);
        this.f = set == eta.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, rz2 rz2Var) {
        ata ataVar;
        Object obj2;
        int i;
        if (rz2Var instanceof ata) {
            ataVar = (ata) rz2Var;
            int i2 = ataVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ataVar.d = i2 - TLObject.FLAG_31;
                obj2 = ataVar.b;
                i = ataVar.d;
                boolean z = true;
                if (i != 0) {
                    e9f.b(obj2);
                    ataVar.a = this;
                    ataVar.d = 1;
                    obj2 = this.a.invoke(obj, ataVar);
                    m03 m03Var = m03.a;
                    if (obj2 == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (i != 1) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = ataVar.a;
                    e9f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                arb arbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) arbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) arbVar.getValue()).getAll();
                all.getClass();
            }
        }
        ataVar = new ata(this, rz2Var);
        obj2 = ataVar.b;
        i = ataVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
