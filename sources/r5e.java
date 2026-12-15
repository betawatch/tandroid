// default package

/* loaded from: classes.dex */
public final class r5e {
    public static e5e a(Object obj, Object obj2) {
        e5e e5eVar = (e5e) obj;
        e5e e5eVar2 = (e5e) obj2;
        if (!e5eVar2.isEmpty()) {
            if (!e5eVar.a) {
                if (e5eVar.isEmpty()) {
                    e5eVar = new e5e();
                } else {
                    e5e e5eVar3 = new e5e(e5eVar);
                    e5eVar3.a = true;
                    e5eVar = e5eVar3;
                }
            }
            e5eVar.b();
            if (!e5eVar2.isEmpty()) {
                e5eVar.putAll(e5eVar2);
            }
        }
        return e5eVar;
    }
}
