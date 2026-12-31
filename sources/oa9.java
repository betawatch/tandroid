// default package

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oa9 implements t66 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ oa9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // t66
    public final void b(w66 w66Var, m66 m66Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xx9 xx9Var = (xx9) obj;
                if (m66Var != m66.ON_CREATE) {
                    xi7.j("Next event must be ON_CREATE");
                    return;
                }
                w66Var.m().b(this);
                Bundle c = xx9Var.g().c("androidx.savedstate.Restarter");
                if (c != null) {
                    ArrayList<String> stringArrayList = c.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        une.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends U> asSubclass = Class.forName(str2, false, oa9.class.getClassLoader()).asSubclass(vx9.class);
                            asSubclass.getClass();
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    newInstance.getClass();
                                    if (!(xx9Var instanceof sqf)) {
                                        une.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                        return;
                                    }
                                    rqf f = ((sqf) xx9Var).f();
                                    cq g = xx9Var.g();
                                    f.getClass();
                                    LinkedHashMap linkedHashMap = f.a;
                                    Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        str3.getClass();
                                        kqf kqfVar = (kqf) linkedHashMap.get(str3);
                                        kqfVar.getClass();
                                        l2i.a(kqfVar, g, xx9Var.m());
                                    }
                                    if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                        g.g();
                                    }
                                } catch (Exception e) {
                                    v8f.h(c50.i("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            v8f.h(zo6.o("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                ix4[] ix4VarArr = (ix4[]) obj;
                if (ix4VarArr.length > 0) {
                    ix4 ix4Var = ix4VarArr[0];
                    throw null;
                }
                if (ix4VarArr.length <= 0) {
                    return;
                }
                ix4 ix4Var2 = ix4VarArr[0];
                throw null;
            default:
                if (m66Var == m66.ON_CREATE) {
                    w66Var.m().b(this);
                    ((sx9) obj).a();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + m66Var).toString());
                }
        }
    }
}
