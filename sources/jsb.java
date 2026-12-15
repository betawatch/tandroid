// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jsb {
    public static final jsb a;
    public static final jsb b;
    public static final jsb c;
    public static final /* synthetic */ jsb[] d;

    static {
        jsb jsbVar = new jsb("LEFT", 0);
        a = jsbVar;
        jsb jsbVar2 = new jsb("CENTER", 1);
        b = jsbVar2;
        jsb jsbVar3 = new jsb("RIGHT", 2);
        c = jsbVar3;
        d = new jsb[]{jsbVar, jsbVar2, jsbVar3};
    }

    public static jsb valueOf(String str) {
        return (jsb) Enum.valueOf(jsb.class, str);
    }

    public static jsb[] values() {
        return (jsb[]) d.clone();
    }
}
