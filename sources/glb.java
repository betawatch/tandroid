// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class glb {
    public static final glb a;
    public static final glb b;
    public static final glb c;
    public static final /* synthetic */ glb[] d;

    static {
        glb glbVar = new glb("LEFT", 0);
        a = glbVar;
        glb glbVar2 = new glb("CENTER", 1);
        b = glbVar2;
        glb glbVar3 = new glb("RIGHT", 2);
        c = glbVar3;
        d = new glb[]{glbVar, glbVar2, glbVar3};
    }

    public static glb valueOf(String str) {
        return (glb) Enum.valueOf(glb.class, str);
    }

    public static glb[] values() {
        return (glb[]) d.clone();
    }
}
