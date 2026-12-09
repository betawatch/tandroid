// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tra {
    public final fa3 a;
    public final ura b;
    public final Context c;
    public final String d;
    public final gpb e;
    public final LinkedHashSet f;

    public tra(Context context, String str, Set set, fa3 fa3Var, ura uraVar) {
        set.getClass();
        zr8 zr8Var = new zr8((byte) 1, context, str);
        this.a = fa3Var;
        this.b = uraVar;
        this.c = context;
        this.d = str;
        this.e = new gpb(zr8Var);
        this.f = set == wra.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, hz2 hz2Var) {
        sra sraVar;
        Object obj2;
        int i;
        if (hz2Var instanceof sra) {
            sraVar = (sra) hz2Var;
            int i2 = sraVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                sraVar.d = i2 - TLObject.FLAG_31;
                obj2 = sraVar.b;
                i = sraVar.d;
                boolean z = true;
                if (i != 0) {
                    f7f.b(obj2);
                    sraVar.a = this;
                    sraVar.d = 1;
                    obj2 = this.a.invoke(obj, sraVar);
                    c03 c03Var = c03.a;
                    if (obj2 == c03Var) {
                        return c03Var;
                    }
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = sraVar.a;
                    f7f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                gpb gpbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) gpbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) gpbVar.getValue()).getAll();
                all.getClass();
            }
        }
        sraVar = new sra(this, hz2Var);
        obj2 = sraVar.b;
        i = sraVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
