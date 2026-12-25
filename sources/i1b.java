// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class i1b {
    public final zc3 a;
    public final j1b b;
    public final Context c;
    public final String d;
    public final wzb e;
    public final LinkedHashSet f;

    public i1b(Context context, String str, Set set, zc3 zc3Var, j1b j1bVar) {
        set.getClass();
        a09 a09Var = new a09((byte) 1, context, str);
        this.a = zc3Var;
        this.b = j1bVar;
        this.c = context;
        this.d = str;
        this.e = new wzb(a09Var);
        this.f = set == l1b.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, w13 w13Var) {
        h1b h1bVar;
        Object obj2;
        int i;
        if (w13Var instanceof h1b) {
            h1bVar = (h1b) w13Var;
            int i2 = h1bVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                h1bVar.d = i2 - TLObject.FLAG_31;
                obj2 = h1bVar.b;
                i = h1bVar.d;
                boolean z = true;
                if (i != 0) {
                    blf.b(obj2);
                    h1bVar.a = this;
                    h1bVar.d = 1;
                    obj2 = this.a.invoke(obj, h1bVar);
                    r23 r23Var = r23.a;
                    if (obj2 == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = h1bVar.a;
                    blf.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                wzb wzbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) wzbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) wzbVar.getValue()).getAll();
                all.getClass();
            }
        }
        h1bVar = new h1b(this, w13Var);
        obj2 = h1bVar.b;
        i = h1bVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
