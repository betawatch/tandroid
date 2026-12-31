// default package

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bma {
    public final i83 a;
    public final cma b;
    public final Context c;
    public final String d;
    public final vjb e;
    public final LinkedHashSet f;

    public bma(Context context, String str, Set set, i83 i83Var, cma cmaVar) {
        set.getClass();
        gp8 gp8Var = new gp8((byte) 1, context, str);
        this.a = i83Var;
        this.b = cmaVar;
        this.c = context;
        this.d = str;
        this.e = new vjb(gp8Var);
        this.f = set == ema.a ? null : new LinkedHashSet(set);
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
    public final Object a(Object obj, ix2 ix2Var) {
        ama amaVar;
        Object obj2;
        int i;
        if (ix2Var instanceof ama) {
            amaVar = (ama) ix2Var;
            int i2 = amaVar.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                amaVar.d = i2 - TLObject.FLAG_31;
                obj2 = amaVar.b;
                i = amaVar.d;
                boolean z = true;
                if (i != 0) {
                    x7i.b(obj2);
                    amaVar.a = this;
                    amaVar.d = 1;
                    obj2 = this.a.invoke(obj, amaVar);
                    dy2 dy2Var = dy2.a;
                    if (obj2 == dy2Var) {
                        return dy2Var;
                    }
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = amaVar.a;
                    x7i.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                vjb vjbVar = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) vjbVar.getValue();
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
                Map<String, ?> all = ((SharedPreferences) vjbVar.getValue()).getAll();
                all.getClass();
            }
        }
        amaVar = new ama(this, ix2Var);
        obj2 = amaVar.b;
        i = amaVar.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
