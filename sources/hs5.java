// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class hs5 extends vs5 {
    public static hs5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        gs5 gs5Var = new gs5(entrySet != null ? entrySet.size() : 4);
        gs5Var.G(entrySet);
        return gs5Var.D();
    }

    @Override // vs5
    /* renamed from: f */
    public final ls5 values() {
        xf9 xf9Var = ((xf9) this).n;
        dt5 dt5Var = xf9Var.b;
        if (dt5Var != null) {
            return dt5Var;
        }
        bg9 d = xf9Var.d();
        xf9Var.b = d;
        return d;
    }

    @Override // vs5, java.util.Map
    public final Collection values() {
        xf9 xf9Var = ((xf9) this).n;
        dt5 dt5Var = xf9Var.b;
        if (dt5Var != null) {
            return dt5Var;
        }
        bg9 d = xf9Var.d();
        xf9Var.b = d;
        return d;
    }
}
