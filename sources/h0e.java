// default package

/* loaded from: classes.dex */
public final class h0e {
    public static uzd a(Object obj, Object obj2) {
        uzd uzdVar = (uzd) obj;
        uzd uzdVar2 = (uzd) obj2;
        if (!uzdVar2.isEmpty()) {
            if (!uzdVar.a) {
                if (uzdVar.isEmpty()) {
                    uzdVar = new uzd();
                } else {
                    uzd uzdVar3 = new uzd(uzdVar);
                    uzdVar3.a = true;
                    uzdVar = uzdVar3;
                }
            }
            uzdVar.b();
            if (!uzdVar2.isEmpty()) {
                uzdVar.putAll(uzdVar2);
            }
        }
        return uzdVar;
    }
}
