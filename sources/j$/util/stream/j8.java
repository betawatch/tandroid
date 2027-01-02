package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public abstract class j8 {
    public static e5 a(Spliterator spliterator, boolean z) {
        Objects.requireNonNull(spliterator);
        return new e5(spliterator, e7.l(spliterator), z);
    }
}
