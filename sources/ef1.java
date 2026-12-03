// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ef1 implements ekb {
    public final List a;

    public ef1(ArrayList arrayList) {
        this.a = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // ekb
    public final int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // ekb
    public final long d(int i) {
        w2f.f(i == 0);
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

    public ef1(List list) {
        this.a = list;
    }
}
