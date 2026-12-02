// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class mqa {
    public static final mqa a;
    public static final mqa b;
    public static final /* synthetic */ mqa[] c;

    static {
        mqa mqaVar = new mqa("ICON", 0);
        a = mqaVar;
        mqa mqaVar2 = new mqa("TEXT", 1);
        b = mqaVar2;
        c = new mqa[]{mqaVar, mqaVar2};
    }

    public static mqa valueOf(String str) {
        return (mqa) Enum.valueOf(mqa.class, str);
    }

    public static mqa[] values() {
        return (mqa[]) c.clone();
    }
}
