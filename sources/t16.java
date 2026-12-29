// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t16 implements Iterator {
    public static final t16 a;
    public static final /* synthetic */ t16[] b;

    static {
        t16 t16Var = new t16("INSTANCE", 0);
        a = t16Var;
        b = new t16[]{t16Var};
    }

    public static t16 valueOf(String str) {
        return (t16) Enum.valueOf(t16.class, str);
    }

    public static t16[] values() {
        return (t16[]) b.clone();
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
        wyh.p("no calls to next() since the last call to remove()", false);
    }
}
