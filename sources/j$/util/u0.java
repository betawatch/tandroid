package j$.util;

import java.util.function.DoubleConsumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public interface u0 extends c1 {
    void forEachRemaining(DoubleConsumer doubleConsumer);

    boolean tryAdvance(DoubleConsumer doubleConsumer);

    @Override // j$.util.c1, j$.util.Spliterator
    u0 trySplit();
}
