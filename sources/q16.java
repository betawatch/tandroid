// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class q16 implements Iterator {
    public static final q16 a;
    public static final /* synthetic */ q16[] b;

    static {
        q16 q16Var = new q16("INSTANCE", 0);
        a = q16Var;
        b = new q16[]{q16Var};
    }

    public static q16 valueOf(String str) {
        return (q16) Enum.valueOf(q16.class, str);
    }

    public static q16[] values() {
        return (q16[]) b.clone();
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
        vaf.o("no calls to next() since the last call to remove()", false);
    }
}
