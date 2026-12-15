// default package

/* loaded from: classes.dex */
public final class p5e {
    public static c5e a(Object obj, Object obj2) {
        c5e c5eVar = (c5e) obj;
        c5e c5eVar2 = (c5e) obj2;
        if (!c5eVar2.isEmpty()) {
            if (!c5eVar.a) {
                if (c5eVar.isEmpty()) {
                    c5eVar = new c5e();
                } else {
                    c5e c5eVar3 = new c5e(c5eVar);
                    c5eVar3.a = true;
                    c5eVar = c5eVar3;
                }
            }
            c5eVar.b();
            if (!c5eVar2.isEmpty()) {
                c5eVar.putAll(c5eVar2);
            }
        }
        return c5eVar;
    }
}
