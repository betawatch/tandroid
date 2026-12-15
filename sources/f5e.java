// default package

/* loaded from: classes.dex */
public final class f5e {
    public static s4e a(Object obj, Object obj2) {
        s4e s4eVar = (s4e) obj;
        s4e s4eVar2 = (s4e) obj2;
        if (!s4eVar2.isEmpty()) {
            if (!s4eVar.a) {
                if (s4eVar.isEmpty()) {
                    s4eVar = new s4e();
                } else {
                    s4e s4eVar3 = new s4e(s4eVar);
                    s4eVar3.a = true;
                    s4eVar = s4eVar3;
                }
            }
            s4eVar.b();
            if (!s4eVar2.isEmpty()) {
                s4eVar.putAll(s4eVar2);
            }
        }
        return s4eVar;
    }
}
