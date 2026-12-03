// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jid {
    public static final jid a;
    public static final /* synthetic */ jid[] b;

    static {
        jid jidVar = new jid("DEFAULT", 0);
        a = jidVar;
        b = new jid[]{jidVar, new jid("SIGNED", 1), new jid("FIXED", 2)};
    }

    public static jid[] values() {
        return (jid[]) b.clone();
    }
}
