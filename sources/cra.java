// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cra {
    public final w93 a;
    public final dra b;
    public final Context c;
    public final String d;
    public final yob e;
    public final LinkedHashSet f;

    public cra(Context context, String str, Set set, w93 w93Var, dra draVar) {
        set.getClass();
        ls8 ls8Var = new ls8((byte) 1, context, str);
        this.a = w93Var;
        this.b = draVar;
        this.c = context;
        this.d = str;
        this.e = new yob(ls8Var);
        this.f = set == fra.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, vy2 vy2Var) {
        bra braVar;
        Object obj2;
        int i;
        if (vy2Var instanceof bra) {
            braVar = (bra) vy2Var;
            int i2 = braVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                braVar.d = i2 - TLObject.FLAG_31;
                obj2 = braVar.b;
                i = braVar.d;
                boolean z = true;
                if (i != 0) {
                    gwh.b(obj2);
                    braVar.a = this;
                    braVar.d = 1;
                    obj2 = this.a.invoke(obj, braVar);
                    qz2 qz2Var = qz2.a;
                    if (obj2 == qz2Var) {
                        return qz2Var;
                    }
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = braVar.a;
                    gwh.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                yob yobVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) yobVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) yobVar.getValue()).getAll();
                all.getClass();
            }
        }
        braVar = new bra(this, vy2Var);
        obj2 = braVar.b;
        i = braVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
