// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class hi6 {
    public static hi6 a(Class cls) {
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
