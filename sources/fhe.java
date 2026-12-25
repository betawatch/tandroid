// default package

/* loaded from: classes.dex */
public final class fhe {
    public static sge a(Object obj, Object obj2) {
        sge sgeVar = (sge) obj;
        sge sgeVar2 = (sge) obj2;
        if (!sgeVar2.isEmpty()) {
            if (!sgeVar.a) {
                if (sgeVar.isEmpty()) {
                    sgeVar = new sge();
                } else {
                    sge sgeVar3 = new sge(sgeVar);
                    sgeVar3.a = true;
                    sgeVar = sgeVar3;
                }
            }
            sgeVar.b();
            if (!sgeVar2.isEmpty()) {
                sgeVar.putAll(sgeVar2);
            }
        }
        return sgeVar;
    }
}
