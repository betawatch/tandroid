// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k66 implements Iterator {
    public static final k66 a;
    public static final /* synthetic */ k66[] b;

    static {
        k66 k66Var = new k66("INSTANCE", 0);
        a = k66Var;
        b = new k66[]{k66Var};
    }

    public static k66 valueOf(String str) {
        return (k66) Enum.valueOf(k66.class, str);
    }

    public static k66[] values() {
        return (k66[]) b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        nif.p("no calls to next() since the last call to remove()", false);
    }
}
