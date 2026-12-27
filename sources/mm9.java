// default package

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mm9 implements ag6 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ mm9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ag6
    public final void b(dg6 dg6Var, tf6 tf6Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                raa raaVar = (raa) obj;
                if (tf6Var != tf6.ON_CREATE) {
                    ns7.j("Next event must be ON_CREATE");
                    return;
                }
                dg6Var.m().b(this);
                Bundle c = raaVar.g().c("androidx.savedstate.Restarter");
                if (c != null) {
                    ArrayList<String> stringArrayList = c.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        ujd.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends U> asSubclass = Class.forName(str2, false, mm9.class.getClassLoader()).asSubclass(paa.class);
                            asSubclass.getClass();
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    newInstance.getClass();
                                    if (!(raaVar instanceof ome)) {
                                        ujd.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                        return;
                                    }
                                    nme f = ((ome) raaVar).f();
                                    nq g = raaVar.g();
                                    f.getClass();
                                    LinkedHashMap linkedHashMap = f.a;
                                    Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        str3.getClass();
                                        ime imeVar = (ime) linkedHashMap.get(str3);
                                        imeVar.getClass();
                                        oyg.a(imeVar, g, raaVar.m());
                                    }
                                    if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                        g.g();
                                    }
                                } catch (Exception e) {
                                    mvd.h(w50.i("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            mvd.h(cz6.n("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                x35[] x35VarArr = (x35[]) obj;
                if (x35VarArr.length > 0) {
                    x35 x35Var = x35VarArr[0];
                    throw null;
                }
                if (x35VarArr.length <= 0) {
                    return;
                }
                x35 x35Var2 = x35VarArr[0];
                throw null;
            default:
                if (tf6Var == tf6.ON_CREATE) {
                    dg6Var.m().b(this);
                    ((maa) obj).a();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + tf6Var).toString());
                }
        }
    }
}
