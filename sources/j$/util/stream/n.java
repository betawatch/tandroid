package j$.util.stream;

import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class n extends l5 {
    public Set b;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.b.contains(obj)) {
            return;
        }
        this.b.add(obj);
        this.a.accept((p5) obj);
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void end() {
        this.b = null;
        this.a.end();
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void n(long j) {
        this.b = new HashSet();
        this.a.n(-1L);
    }
}
