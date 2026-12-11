// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qsa {
    public static final qsa a;
    public static final qsa b;
    public static final /* synthetic */ qsa[] c;

    static {
        qsa qsaVar = new qsa("DEFAULT", 0);
        a = qsaVar;
        qsa qsaVar2 = new qsa("RECORDING", 1);
        b = qsaVar2;
        c = new qsa[]{qsaVar, qsaVar2};
    }

    public static qsa valueOf(String str) {
        return (qsa) Enum.valueOf(qsa.class, str);
    }

    public static qsa[] values() {
        return (qsa[]) c.clone();
    }
}
