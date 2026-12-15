// default package

/* loaded from: classes.dex */
public final class t5e {
    public static g5e a(Object obj, Object obj2) {
        g5e g5eVar = (g5e) obj;
        g5e g5eVar2 = (g5e) obj2;
        if (!g5eVar2.isEmpty()) {
            if (!g5eVar.a) {
                if (g5eVar.isEmpty()) {
                    g5eVar = new g5e();
                } else {
                    g5e g5eVar3 = new g5e(g5eVar);
                    g5eVar3.a = true;
                    g5eVar = g5eVar3;
                }
            }
            g5eVar.b();
            if (!g5eVar2.isEmpty()) {
                g5eVar.putAll(g5eVar2);
            }
        }
        return g5eVar;
    }
}
