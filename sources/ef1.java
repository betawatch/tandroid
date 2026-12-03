// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ef1 implements dkb {
    public final List a;

    public ef1(ArrayList arrayList) {
        this.a = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // dkb
    public final int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // dkb
    public final long d(int i) {
        v2f.f(i == 0);
        return 0L;
    }

    @Override // dkb
    public final List f(long j) {
        return j >= 0 ? this.a : Collections.EMPTY_LIST;
    }

    @Override // dkb
    public final int g() {
        return 1;
    }

    public ef1(List list) {
        this.a = list;
    }
}
