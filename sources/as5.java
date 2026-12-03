// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class as5 extends os5 {
    public static as5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        zr5 zr5Var = new zr5(entrySet != null ? entrySet.size() : 4);
        zr5Var.G(entrySet);
        return zr5Var.E();
    }

    @Override // os5
    /* renamed from: f */
    public final es5 values() {
        se9 se9Var = ((se9) this).n;
        ws5 ws5Var = se9Var.b;
        if (ws5Var != null) {
            return ws5Var;
        }
        we9 d = se9Var.d();
        se9Var.b = d;
        return d;
    }

    @Override // os5, java.util.Map
    public final Collection values() {
        se9 se9Var = ((se9) this).n;
        ws5 ws5Var = se9Var.b;
        if (ws5Var != null) {
            return ws5Var;
        }
        we9 d = se9Var.d();
        se9Var.b = d;
        return d;
    }
}
