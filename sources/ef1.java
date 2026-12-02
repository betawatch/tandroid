// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
