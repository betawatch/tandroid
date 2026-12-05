// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kqa {
    public final v93 a;
    public final lqa b;
    public final Context c;
    public final String d;
    public final cob e;
    public final LinkedHashSet f;

    public kqa(Context context, String str, Set set, v93 v93Var, lqa lqaVar) {
        set.getClass();
        nq8 nq8Var = new nq8((byte) 1, context, str);
        this.a = v93Var;
        this.b = lqaVar;
        this.c = context;
        this.d = str;
        this.e = new cob(nq8Var);
        this.f = set == nqa.a ? null : new LinkedHashSet(set);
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
        jqa jqaVar;
        Object obj2;
        int i;
        if (xy2Var instanceof jqa) {
            jqaVar = (jqa) xy2Var;
            int i2 = jqaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jqaVar.d = i2 - TLObject.FLAG_31;
                obj2 = jqaVar.b;
                i = jqaVar.d;
                boolean z = true;
                if (i != 0) {
                    e6f.b(obj2);
                    jqaVar.a = this;
                    jqaVar.d = 1;
                    obj2 = this.a.invoke(obj, jqaVar);
                    sz2 sz2Var = sz2.a;
                    if (obj2 == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = jqaVar.a;
                    e6f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                cob cobVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) cobVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) cobVar.getValue()).getAll();
                all.getClass();
            }
        }
        jqaVar = new jqa(this, xy2Var);
        obj2 = jqaVar.b;
        i = jqaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
