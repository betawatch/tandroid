// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class m6c {
    public static final m6c a;
    public static final m6c b;
    public static final m6c c;
    public static final /* synthetic */ m6c[] d;

    static {
        m6c m6cVar = new m6c("TOP", 0);
        a = m6cVar;
        m6c m6cVar2 = new m6c("LEFT", 1);
        b = m6cVar2;
        m6c m6cVar3 = new m6c("BOTTOM", 2);
        c = m6cVar3;
        d = new m6c[]{m6cVar, m6cVar2, m6cVar3};
    }

    public static m6c valueOf(String str) {
        return (m6c) Enum.valueOf(m6c.class, str);
    }

    public static m6c[] values() {
        return (m6c[]) d.clone();
    }
}
