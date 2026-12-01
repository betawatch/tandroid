// default package

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pa9 implements i66 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ pa9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i66
    public final void b(l66 l66Var, b66 b66Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                oy9 oy9Var = (oy9) obj;
                if (b66Var != b66.ON_CREATE) {
                    i27.c("Next event must be ON_CREATE");
                    return;
                }
                l66Var.m().b(this);
                Bundle c = oy9Var.g().c("androidx.savedstate.Restarter");
                if (c != null) {
                    ArrayList<String> stringArrayList = c.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        qmb.g("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends U> asSubclass = Class.forName(str2, false, pa9.class.getClassLoader()).asSubclass(my9.class);
                            asSubclass.getClass();
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    newInstance.getClass();
                                    if (!(oy9Var instanceof vmc)) {
                                        qmb.g("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                        return;
                                    }
                                    umc f = ((vmc) oy9Var).f();
                                    no g = oy9Var.g();
                                    f.getClass();
                                    LinkedHashMap linkedHashMap = f.a;
                                    Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        str3.getClass();
                                        qmc qmcVar = (qmc) linkedHashMap.get(str3);
                                        qmcVar.getClass();
                                        bye.a(qmcVar, g, oy9Var.m());
                                    }
                                    if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                        g.g();
                                    }
                                } catch (Exception e) {
                                    kic.g(m00.i("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            kic.g(sw6.o("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                uw4[] uw4VarArr = (uw4[]) obj;
                if (uw4VarArr.length > 0) {
                    uw4 uw4Var = uw4VarArr[0];
                    throw null;
                }
                if (uw4VarArr.length <= 0) {
                    return;
                }
                uw4 uw4Var2 = uw4VarArr[0];
                throw null;
            default:
                if (b66Var == b66.ON_CREATE) {
                    l66Var.m().b(this);
                    ((jy9) obj).a();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + b66Var).toString());
                }
        }
    }
}
