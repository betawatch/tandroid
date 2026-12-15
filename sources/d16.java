// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class d16 implements Iterator {
    public static final d16 a;
    public static final /* synthetic */ d16[] b;

    static {
        d16 d16Var = new d16("INSTANCE", 0);
        a = d16Var;
        b = new d16[]{d16Var};
    }

    public static d16 valueOf(String str) {
        return (d16) Enum.valueOf(d16.class, str);
    }

    public static d16[] values() {
        return (d16[]) b.clone();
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
        m7f.o("no calls to next() since the last call to remove()", false);
    }
}
