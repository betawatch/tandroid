// default package

/* loaded from: classes.dex */
public final class b3e {
    public static o2e a(Object obj, Object obj2) {
        o2e o2eVar = (o2e) obj;
        o2e o2eVar2 = (o2e) obj2;
        if (!o2eVar2.isEmpty()) {
            if (!o2eVar.a) {
                if (o2eVar.isEmpty()) {
                    o2eVar = new o2e();
                } else {
                    o2e o2eVar3 = new o2e(o2eVar);
                    o2eVar3.a = true;
                    o2eVar = o2eVar3;
                }
            }
            o2eVar.b();
            if (!o2eVar2.isEmpty()) {
                o2eVar.putAll(o2eVar2);
            }
        }
        return o2eVar;
    }
}
