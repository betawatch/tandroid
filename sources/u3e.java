// default package

/* loaded from: classes.dex */
public final class u3e {
    public static h3e a(Object obj, Object obj2) {
        h3e h3eVar = (h3e) obj;
        h3e h3eVar2 = (h3e) obj2;
        if (!h3eVar2.isEmpty()) {
            if (!h3eVar.a) {
                if (h3eVar.isEmpty()) {
                    h3eVar = new h3e();
                } else {
                    h3e h3eVar3 = new h3e(h3eVar);
                    h3eVar3.a = true;
                    h3eVar = h3eVar3;
                }
            }
            h3eVar.b();
            if (!h3eVar2.isEmpty()) {
                h3eVar.putAll(h3eVar2);
            }
        }
        return h3eVar;
    }
}
