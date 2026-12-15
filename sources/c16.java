// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class c16 implements Iterator {
    public static final c16 a;
    public static final /* synthetic */ c16[] b;

    static {
        c16 c16Var = new c16("INSTANCE", 0);
        a = c16Var;
        b = new c16[]{c16Var};
    }

    public static c16 valueOf(String str) {
        return (c16) Enum.valueOf(c16.class, str);
    }

    public static c16[] values() {
        return (c16[]) b.clone();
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
        k7f.o("no calls to next() since the last call to remove()", false);
    }
}
