package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Consumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class w7 extends x7 implements j$.util.z0 {
    @Override // j$.util.stream.z7
    public final Spliterator a(Spliterator spliterator, long j, long j2, long j3, long j4) {
        return new w7((j$.util.z0) spliterator, j, j2, j3, j4);
    }

    @Override // j$.util.stream.x7
    public final Object b() {
        return new e2((byte) 1);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.time.a.j(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.time.a.A(this, consumer);
    }
}
