// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mra {
    public final da3 a;
    public final nra b;
    public final Context c;
    public final String d;
    public final cpb e;
    public final LinkedHashSet f;

    public mra(Context context, String str, Set set, da3 da3Var, nra nraVar) {
        set.getClass();
        pr8 pr8Var = new pr8((byte) 1, context, str);
        this.a = da3Var;
        this.b = nraVar;
        this.c = context;
        this.d = str;
        this.e = new cpb(pr8Var);
        this.f = set == pra.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, ez2 ez2Var) {
        lra lraVar;
        Object obj2;
        int i;
        if (ez2Var instanceof lra) {
            lraVar = (lra) ez2Var;
            int i2 = lraVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                lraVar.d = i2 - TLObject.FLAG_31;
                obj2 = lraVar.b;
                i = lraVar.d;
                boolean z = true;
                if (i != 0) {
                    w6f.b(obj2);
                    lraVar.a = this;
                    lraVar.d = 1;
                    obj2 = this.a.invoke(obj, lraVar);
                    zz2 zz2Var = zz2.a;
                    if (obj2 == zz2Var) {
                        return zz2Var;
                    }
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = lraVar.a;
                    w6f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                cpb cpbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) cpbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) cpbVar.getValue()).getAll();
                all.getClass();
            }
        }
        lraVar = new lra(this, ez2Var);
        obj2 = lraVar.b;
        i = lraVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
