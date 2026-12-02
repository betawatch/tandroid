// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class er5 extends sr5 {
    public static er5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        dr5 dr5Var = new dr5(entrySet != null ? entrySet.size() : 4);
        dr5Var.F(entrySet);
        return dr5Var.D();
    }

    @Override // sr5
    /* renamed from: f */
    public final ir5 values() {
        ce9 ce9Var = ((ce9) this).n;
        as5 as5Var = ce9Var.b;
        if (as5Var != null) {
            return as5Var;
        }
        ge9 d = ce9Var.d();
        ce9Var.b = d;
        return d;
    }

    @Override // sr5, java.util.Map
    public final Collection values() {
        ce9 ce9Var = ((ce9) this).n;
        as5 as5Var = ce9Var.b;
        if (as5Var != null) {
            return as5Var;
        }
        ge9 d = ce9Var.d();
        ce9Var.b = d;
        return d;
    }
}
