// default package

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hb9 implements b76 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ hb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // b76
    public final void b(e76 e76Var, u66 u66Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ez9 ez9Var = (ez9) obj;
                if (u66Var != u66.ON_CREATE) {
                    a37.c("Next event must be ON_CREATE");
                    return;
                }
                e76Var.m().b(this);
                Bundle c = ez9Var.g().c("androidx.savedstate.Restarter");
                if (c != null) {
                    ArrayList<String> stringArrayList = c.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        jnb.g("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends U> asSubclass = Class.forName(str2, false, hb9.class.getClassLoader()).asSubclass(cz9.class);
                            asSubclass.getClass();
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    newInstance.getClass();
                                    if (!(ez9Var instanceof tnc)) {
                                        jnb.g("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                        return;
                                    }
                                    snc f = ((tnc) ez9Var).f();
                                    ap g = ez9Var.g();
                                    f.getClass();
                                    LinkedHashMap linkedHashMap = f.a;
                                    Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        str3.getClass();
                                        onc oncVar = (onc) linkedHashMap.get(str3);
                                        oncVar.getClass();
                                        zye.a(oncVar, g, ez9Var.m());
                                    }
                                    if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                        g.g();
                                    }
                                } catch (Exception e) {
                                    qkc.f(z00.i("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            qkc.f(ig4.y("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                nx4[] nx4VarArr = (nx4[]) obj;
                if (nx4VarArr.length > 0) {
                    nx4 nx4Var = nx4VarArr[0];
                    throw null;
                }
                if (nx4VarArr.length <= 0) {
                    return;
                }
                nx4 nx4Var2 = nx4VarArr[0];
                throw null;
            default:
                if (u66Var == u66.ON_CREATE) {
                    e76Var.m().b(this);
                    ((zy9) obj).a();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + u66Var).toString());
                }
        }
    }
}
