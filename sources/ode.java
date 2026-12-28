// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ode {
    public static final ode a;
    public static final ode b;
    public static final ode c;
    public static final /* synthetic */ ode[] d;

    static {
        ode odeVar = new ode("LEFT", 0);
        a = odeVar;
        ode odeVar2 = new ode("CENTER", 1);
        b = odeVar2;
        ode odeVar3 = new ode("RIGHT", 2);
        c = odeVar3;
        d = new ode[]{odeVar, odeVar2, odeVar3};
    }

    public static ode valueOf(String str) {
        return (ode) Enum.valueOf(ode.class, str);
    }

    public static ode[] values() {
        return (ode[]) d.clone();
    }
}
