// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uqb {
    public static final uqb a;
    public static final uqb b;
    public static final uqb c;
    public static final /* synthetic */ uqb[] d;

    static {
        uqb uqbVar = new uqb("LEFT", 0);
        a = uqbVar;
        uqb uqbVar2 = new uqb("CENTER", 1);
        b = uqbVar2;
        uqb uqbVar3 = new uqb("RIGHT", 2);
        c = uqbVar3;
        d = new uqb[]{uqbVar, uqbVar2, uqbVar3};
    }

    public static uqb valueOf(String str) {
        return (uqb) Enum.valueOf(uqb.class, str);
    }

    public static uqb[] values() {
        return (uqb[]) d.clone();
    }
}
