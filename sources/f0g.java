// default package

/* loaded from: classes.dex */
public final class f0g {
    public static szf a(Object obj, Object obj2) {
        szf szfVar = (szf) obj;
        szf szfVar2 = (szf) obj2;
        if (!szfVar2.isEmpty()) {
            if (!szfVar.a) {
                if (szfVar.isEmpty()) {
                    szfVar = new szf();
                } else {
                    szf szfVar3 = new szf(szfVar);
                    szfVar3.a = true;
                    szfVar = szfVar3;
                }
            }
            szfVar.b();
            if (!szfVar2.isEmpty()) {
                szfVar.putAll(szfVar2);
            }
        }
        return szfVar;
    }
}
