// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ama {
    public final f83 a;
    public final bma b;
    public final Context c;
    public final String d;
    public final jjb e;
    public final LinkedHashSet f;

    public ama(Context context, String str, Set set, f83 f83Var, bma bmaVar) {
        set.getClass();
        am8 am8Var = new am8((byte) 1, context, str);
        this.a = f83Var;
        this.b = bmaVar;
        this.c = context;
        this.d = str;
        this.e = new jjb(am8Var);
        this.f = set == dma.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, jx2 jx2Var) {
        zla zlaVar;
        Object obj2;
        int i;
        if (jx2Var instanceof zla) {
            zlaVar = (zla) jx2Var;
            int i2 = zlaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zlaVar.d = i2 - TLObject.FLAG_31;
                obj2 = zlaVar.b;
                i = zlaVar.d;
                boolean z = true;
                if (i != 0) {
                    k0f.b(obj2);
                    zlaVar.a = this;
                    zlaVar.d = 1;
                    obj2 = this.a.invoke(obj, zlaVar);
                    ey2 ey2Var = ey2.a;
                    if (obj2 == ey2Var) {
                        return ey2Var;
                    }
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = zlaVar.a;
                    k0f.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                jjb jjbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) jjbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) jjbVar.getValue()).getAll();
                all.getClass();
            }
        }
        zlaVar = new zla(this, jx2Var);
        obj2 = zlaVar.b;
        i = zlaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
