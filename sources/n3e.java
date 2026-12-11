// default package

/* loaded from: classes.dex */
public final class n3e {
    public static a3e a(Object obj, Object obj2) {
        a3e a3eVar = (a3e) obj;
        a3e a3eVar2 = (a3e) obj2;
        if (!a3eVar2.isEmpty()) {
            if (!a3eVar.a) {
                if (a3eVar.isEmpty()) {
                    a3eVar = new a3e();
                } else {
                    a3e a3eVar3 = new a3e(a3eVar);
                    a3eVar3.a = true;
                    a3eVar = a3eVar3;
                }
            }
            a3eVar.b();
            if (!a3eVar2.isEmpty()) {
                a3eVar.putAll(a3eVar2);
            }
        }
        return a3eVar;
    }
}
