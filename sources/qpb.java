// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qpb {
    public static final qpb a;
    public static final qpb b;
    public static final qpb c;
    public static final /* synthetic */ qpb[] d;

    static {
        qpb qpbVar = new qpb("LEFT", 0);
        a = qpbVar;
        qpb qpbVar2 = new qpb("CENTER", 1);
        b = qpbVar2;
        qpb qpbVar3 = new qpb("RIGHT", 2);
        c = qpbVar3;
        d = new qpb[]{qpbVar, qpbVar2, qpbVar3};
    }

    public static qpb valueOf(String str) {
        return (qpb) Enum.valueOf(qpb.class, str);
    }

    public static qpb[] values() {
        return (qpb[]) d.clone();
    }
}
