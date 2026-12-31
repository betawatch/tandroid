package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public abstract class j8 {
    public static e5 a(Spliterator spliterator, boolean z) {
        Objects.requireNonNull(spliterator);
        return new e5(spliterator, e7.l(spliterator), z);
    }
}
