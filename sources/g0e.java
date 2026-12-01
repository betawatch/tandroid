// default package

/* loaded from: classes.dex */
public final class g0e {
    public static tzd a(Object obj, Object obj2) {
        tzd tzdVar = (tzd) obj;
        tzd tzdVar2 = (tzd) obj2;
        if (!tzdVar2.isEmpty()) {
            if (!tzdVar.a) {
                if (tzdVar.isEmpty()) {
                    tzdVar = new tzd();
                } else {
                    tzd tzdVar3 = new tzd(tzdVar);
                    tzdVar3.a = true;
                    tzdVar = tzdVar3;
                }
            }
            tzdVar.b();
            if (!tzdVar2.isEmpty()) {
                tzdVar.putAll(tzdVar2);
            }
        }
        return tzdVar;
    }
}
