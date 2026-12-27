// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i76 implements Iterator {
    public static final i76 a;
    public static final /* synthetic */ i76[] b;

    static {
        i76 i76Var = new i76("INSTANCE", 0);
        a = i76Var;
        b = new i76[]{i76Var};
    }

    public static i76 valueOf(String str) {
        return (i76) Enum.valueOf(i76.class, str);
    }

    public static i76[] values() {
        return (i76[]) b.clone();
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
        v2h.p("no calls to next() since the last call to remove()", false);
    }
}
