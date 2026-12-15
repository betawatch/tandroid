// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class a16 implements Iterator {
    public static final a16 a;
    public static final /* synthetic */ a16[] b;

    static {
        a16 a16Var = new a16("INSTANCE", 0);
        a = a16Var;
        b = new a16[]{a16Var};
    }

    public static a16 valueOf(String str) {
        return (a16) Enum.valueOf(a16.class, str);
    }

    public static a16[] values() {
        return (a16[]) b.clone();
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
        a7f.o("no calls to next() since the last call to remove()", false);
    }
}
