// default package

/* loaded from: classes.dex */
public final class d3h {
    public static q2h a(Object obj, Object obj2) {
        q2h q2hVar = (q2h) obj;
        q2h q2hVar2 = (q2h) obj2;
        if (!q2hVar2.isEmpty()) {
            if (!q2hVar.a) {
                if (q2hVar.isEmpty()) {
                    q2hVar = new q2h();
                } else {
                    q2h q2hVar3 = new q2h(q2hVar);
                    q2hVar3.a = true;
                    q2hVar = q2hVar3;
                }
            }
            q2hVar.b();
            if (!q2hVar2.isEmpty()) {
                q2hVar.putAll(q2hVar2);
            }
        }
        return q2hVar;
    }
}
