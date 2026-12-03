// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ff1 implements ekb {
    public final List a;

    public ff1(ArrayList arrayList) {
        this.a = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // ekb
    public final int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // ekb
    public final long d(int i) {
        v2f.f(i == 0);
        return 0L;
    }

    @Override // ekb
    public final List f(long j) {
        return j >= 0 ? this.a : Collections.EMPTY_LIST;
    }

    @Override // ekb
    public final int g() {
        return 1;
    }

    public ff1(List list) {
        this.a = list;
    }
}
