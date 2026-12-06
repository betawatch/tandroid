// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kf1 implements zlb {
    public final List a;

    public kf1(ArrayList arrayList) {
        this.a = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // zlb
    public final int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // zlb
    public final long d(int i) {
        u4f.f(i == 0);
        return 0L;
    }

    @Override // zlb
    public final List f(long j) {
        return j >= 0 ? this.a : Collections.EMPTY_LIST;
    }

    @Override // zlb
    public final int g() {
        return 1;
    }

    public kf1(List list) {
        this.a = list;
    }
}
