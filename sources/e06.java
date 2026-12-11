// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class e06 implements Iterator {
    public static final e06 a;
    public static final /* synthetic */ e06[] b;

    static {
        e06 e06Var = new e06("INSTANCE", 0);
        a = e06Var;
        b = new e06[]{e06Var};
    }

    public static e06 valueOf(String str) {
        return (e06) Enum.valueOf(e06.class, str);
    }

    public static e06[] values() {
        return (e06[]) b.clone();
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
        g5f.o("no calls to next() since the last call to remove()", false);
    }
}
