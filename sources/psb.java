// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class psb {
    public static final psb a;
    public static final psb b;
    public static final psb c;
    public static final /* synthetic */ psb[] d;

    static {
        psb psbVar = new psb("LEFT", 0);
        a = psbVar;
        psb psbVar2 = new psb("CENTER", 1);
        b = psbVar2;
        psb psbVar3 = new psb("RIGHT", 2);
        c = psbVar3;
        d = new psb[]{psbVar, psbVar2, psbVar3};
    }

    public static psb valueOf(String str) {
        return (psb) Enum.valueOf(psb.class, str);
    }

    public static psb[] values() {
        return (psb[]) d.clone();
    }
}
