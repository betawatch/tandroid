// default package

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class o89 implements c56 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ o89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // c56
    public final void b(f56 f56Var, v46 v46Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ow9 ow9Var = (ow9) obj;
                if (v46Var != v46.ON_CREATE) {
                    c17.c("Next event must be ON_CREATE");
                    return;
                }
                f56Var.m().b(this);
                Bundle c = ow9Var.g().c("androidx.savedstate.Restarter");
                if (c != null) {
                    ArrayList<String> stringArrayList = c.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        okb.g("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends U> asSubclass = Class.forName(str2, false, o89.class.getClassLoader()).asSubclass(mw9.class);
                            asSubclass.getClass();
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    newInstance.getClass();
                                    if (!(ow9Var instanceof vkc)) {
                                        okb.g("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                        return;
                                    }
                                    ukc f = ((vkc) ow9Var).f();
                                    op g = ow9Var.g();
                                    f.getClass();
                                    LinkedHashMap linkedHashMap = f.a;
                                    Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        str3.getClass();
                                        qkc qkcVar = (qkc) linkedHashMap.get(str3);
                                        qkcVar.getClass();
                                        ove.a(qkcVar, g, ow9Var.m());
                                    }
                                    if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                        g.g();
                                    }
                                } catch (Exception e) {
                                    okb.h(b10.i("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            okb.h(te4.y("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                xv4[] xv4VarArr = (xv4[]) obj;
                if (xv4VarArr.length > 0) {
                    xv4 xv4Var = xv4VarArr[0];
                    throw null;
                }
                if (xv4VarArr.length <= 0) {
                    return;
                }
                xv4 xv4Var2 = xv4VarArr[0];
                throw null;
            default:
                if (v46Var == v46.ON_CREATE) {
                    f56Var.m().b(this);
                    ((jw9) obj).a();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + v46Var).toString());
                }
        }
    }
}
