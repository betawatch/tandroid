// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class k76 implements Iterator {
    public static final k76 a;
    public static final /* synthetic */ k76[] b;

    static {
        k76 k76Var = new k76("INSTANCE", 0);
        a = k76Var;
        b = new k76[]{k76Var};
    }

    public static k76 valueOf(String str) {
        return (k76) Enum.valueOf(k76.class, str);
    }

    public static k76[] values() {
        return (k76[]) b.clone();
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
        i4h.p("no calls to next() since the last call to remove()", false);
    }
}
