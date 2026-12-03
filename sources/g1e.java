// default package

/* loaded from: classes.dex */
public final class g1e {
    public static t0e a(Object obj, Object obj2) {
        t0e t0eVar = (t0e) obj;
        t0e t0eVar2 = (t0e) obj2;
        if (!t0eVar2.isEmpty()) {
            if (!t0eVar.a) {
                if (t0eVar.isEmpty()) {
                    t0eVar = new t0e();
                } else {
                    t0e t0eVar3 = new t0e(t0eVar);
                    t0eVar3.a = true;
                    t0eVar = t0eVar3;
                }
            }
            t0eVar.b();
            if (!t0eVar2.isEmpty()) {
                t0eVar.putAll(t0eVar2);
            }
        }
        return t0eVar;
    }
}
