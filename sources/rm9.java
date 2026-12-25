// default package

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rm9 implements hg6 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ rm9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hg6
    public final void b(kg6 kg6Var, ag6 ag6Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yaa yaaVar = (yaa) obj;
                if (ag6Var != ag6.ON_CREATE) {
                    rs7.h("Next event must be ON_CREATE");
                    return;
                }
                kg6Var.m().b(this);
                Bundle c = yaaVar.g().c("androidx.savedstate.Restarter");
                if (c != null) {
                    ArrayList<String> stringArrayList = c.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        qac.g("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends U> asSubclass = Class.forName(str2, false, rm9.class.getClassLoader()).asSubclass(waa.class);
                            asSubclass.getClass();
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    newInstance.getClass();
                                    if (!(yaaVar instanceof m3d)) {
                                        qac.g("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                        return;
                                    }
                                    l3d f = ((m3d) yaaVar).f();
                                    pq g = yaaVar.g();
                                    f.getClass();
                                    LinkedHashMap linkedHashMap = f.a;
                                    Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        str3.getClass();
                                        g3d g3dVar = (g3d) linkedHashMap.get(str3);
                                        g3dVar.getClass();
                                        nff.a(g3dVar, g, yaaVar.m());
                                    }
                                    if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                        g.g();
                                    }
                                } catch (Exception e) {
                                    qac.h(y50.i("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            qac.h(jz6.n("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                b45[] b45VarArr = (b45[]) obj;
                if (b45VarArr.length > 0) {
                    b45 b45Var = b45VarArr[0];
                    throw null;
                }
                if (b45VarArr.length <= 0) {
                    return;
                }
                b45 b45Var2 = b45VarArr[0];
                throw null;
            default:
                if (ag6Var == ag6.ON_CREATE) {
                    kg6Var.m().b(this);
                    ((taa) obj).a();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + ag6Var).toString());
                }
        }
    }
}
