// default package

/* loaded from: classes.dex */
public final class lxd {
    public static ywd a(Object obj, Object obj2) {
        ywd ywdVar = (ywd) obj;
        ywd ywdVar2 = (ywd) obj2;
        if (!ywdVar2.isEmpty()) {
            if (!ywdVar.a) {
                if (ywdVar.isEmpty()) {
                    ywdVar = new ywd();
                } else {
                    ywd ywdVar3 = new ywd(ywdVar);
                    ywdVar3.a = true;
                    ywdVar = ywdVar3;
                }
            }
            ywdVar.b();
            if (!ywdVar2.isEmpty()) {
                ywdVar.putAll(ywdVar2);
            }
        }
        return ywdVar;
    }
}
