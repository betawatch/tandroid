package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.Consumer$-CC;
import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.IntFunction;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class o extends f5 {
    public static l2 T(a aVar, Spliterator spliterator) {
        j$.time.format.a aVar2 = new j$.time.format.a((byte) 24);
        j$.time.format.a aVar3 = new j$.time.format.a((byte) 25);
        j$.time.format.a aVar4 = new j$.time.format.a((byte) 26);
        Objects.requireNonNull(aVar2);
        Objects.requireNonNull(aVar3);
        Objects.requireNonNull(aVar4);
        return new l2((Collection) new c4(f7.REFERENCE, aVar4, aVar3, aVar2, (byte) 3).b(aVar, spliterator));
    }

    @Override // j$.util.stream.a
    public final h2 J(a aVar, Spliterator spliterator, IntFunction intFunction) {
        if (e7.DISTINCT.n(aVar.f)) {
            return aVar.B(spliterator, false, intFunction);
        }
        if (e7.ORDERED.n(aVar.f)) {
            return T(aVar, spliterator);
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Consumer consumer = new Consumer() { // from class: j$.util.stream.l
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void x(Object obj) {
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                if (obj == null) {
                    atomicBoolean2.set(true);
                } else {
                    concurrentHashMap.putIfAbsent(obj, Boolean.TRUE);
                }
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                return Consumer$-CC.$default$andThen(this, consumer2);
            }
        };
        Objects.requireNonNull(consumer);
        new r0(consumer, false).d(aVar, spliterator);
        Collection keySet = concurrentHashMap.keySet();
        if (atomicBoolean.get()) {
            HashSet hashSet = new HashSet(keySet);
            hashSet.add(null);
            keySet = hashSet;
        }
        return new l2(keySet);
    }

    @Override // j$.util.stream.a
    public final Spliterator K(a aVar, Spliterator spliterator) {
        return e7.DISTINCT.n(aVar.f) ? aVar.S(spliterator) : e7.ORDERED.n(aVar.f) ? T(aVar, spliterator).spliterator() : new n7(aVar.S(spliterator), new ConcurrentHashMap());
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        Objects.requireNonNull(p5Var);
        return e7.DISTINCT.n(i) ? p5Var : e7.SORTED.n(i) ? new m(p5Var) : new n(p5Var);
    }
}
