// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s16 implements Iterator {
    public static final s16 a;
    public static final /* synthetic */ s16[] b;

    static {
        s16 s16Var = new s16("INSTANCE", 0);
        a = s16Var;
        b = new s16[]{s16Var};
    }

    public static s16 valueOf(String str) {
        return (s16) Enum.valueOf(s16.class, str);
    }

    public static s16[] values() {
        return (s16[]) b.clone();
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
        evh.p("no calls to next() since the last call to remove()", false);
    }
}
