// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jg1 implements owb {
    public final List a;

    public jg1(ArrayList arrayList) {
        this.a = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // owb
    public final int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // owb
    public final long d(int i) {
        nif.f(i == 0);
        return 0L;
    }

    @Override // owb
    public final List h(long j) {
        return j >= 0 ? this.a : Collections.EMPTY_LIST;
    }

    @Override // owb
    public final int l() {
        return 1;
    }

    public jg1(List list) {
        this.a = list;
    }
}
