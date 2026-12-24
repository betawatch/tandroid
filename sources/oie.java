// default package

/* loaded from: classes.dex */
public final class oie {
    public static bie a(Object obj, Object obj2) {
        bie bieVar = (bie) obj;
        bie bieVar2 = (bie) obj2;
        if (!bieVar2.isEmpty()) {
            if (!bieVar.a) {
                if (bieVar.isEmpty()) {
                    bieVar = new bie();
                } else {
                    bie bieVar3 = new bie(bieVar);
                    bieVar3.a = true;
                    bieVar = bieVar3;
                }
            }
            bieVar.b();
            if (!bieVar2.isEmpty()) {
                bieVar.putAll(bieVar2);
            }
        }
        return bieVar;
    }
}
