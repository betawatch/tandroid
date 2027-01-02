// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class cg6 {
    public static cg6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            nl nlVar = new nl((byte) 0);
            nlVar.b = simpleName;
            return nlVar;
        }
        String simpleName2 = cls.getSimpleName();
        nl nlVar2 = new nl((byte) 1);
        nlVar2.b = Logger.getLogger(simpleName2);
        return nlVar2;
    }

    public abstract void b(String str);
}
