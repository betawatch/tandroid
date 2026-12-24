// default package

/* loaded from: classes.dex */
public final class b9e {
    public static o8e a(Object obj, Object obj2) {
        o8e o8eVar = (o8e) obj;
        o8e o8eVar2 = (o8e) obj2;
        if (!o8eVar2.isEmpty()) {
            if (!o8eVar.a) {
                if (o8eVar.isEmpty()) {
                    o8eVar = new o8e();
                } else {
                    o8e o8eVar3 = new o8e(o8eVar);
                    o8eVar3.a = true;
                    o8eVar = o8eVar3;
                }
            }
            o8eVar.b();
            if (!o8eVar2.isEmpty()) {
                o8eVar.putAll(o8eVar2);
            }
        }
        return o8eVar;
    }
}
