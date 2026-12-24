// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class of1 implements vqb {
    public final List a;

    public of1(ArrayList arrayList) {
        this.a = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // vqb
    public final int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // vqb
    public final long e(int i) {
        uaf.f(i == 0);
        return 0L;
    }

    @Override // vqb
    public final List f(long j) {
        return j >= 0 ? this.a : Collections.EMPTY_LIST;
    }

    @Override // vqb
    public final int g() {
        return 1;
    }

    public of1(List list) {
        this.a = list;
    }
}
