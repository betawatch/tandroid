// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class rt5 extends fu5 {
    public static rt5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        qt5 qt5Var = new qt5(entrySet != null ? entrySet.size() : 4);
        qt5Var.G(entrySet);
        return qt5Var.E();
    }

    @Override // fu5
    /* renamed from: f */
    public final vt5 values() {
        ch9 ch9Var = ((ch9) this).n;
        nu5 nu5Var = ch9Var.b;
        if (nu5Var != null) {
            return nu5Var;
        }
        gh9 d = ch9Var.d();
        ch9Var.b = d;
        return d;
    }

    @Override // fu5, java.util.Map
    public final Collection values() {
        ch9 ch9Var = ((ch9) this).n;
        nu5 nu5Var = ch9Var.b;
        if (nu5Var != null) {
            return nu5Var;
        }
        gh9 d = ch9Var.d();
        ch9Var.b = d;
        return d;
    }
}
