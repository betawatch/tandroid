// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hxd {
    public static final hxd a;
    public static final /* synthetic */ hxd[] b;

    static {
        hxd hxdVar = new hxd("DEFAULT", 0);
        a = hxdVar;
        b = new hxd[]{hxdVar, new hxd("SIGNED", 1), new hxd("FIXED", 2)};
    }

    public static hxd[] values() {
        return (hxd[]) b.clone();
    }
}
