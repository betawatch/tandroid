package com.google.android.play.core.integrity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class au implements zad {
    private final dbd a;
    private final dbd b;

    public au(dbd dbdVar, dbd dbdVar2) {
        this.a = dbdVar;
        this.b = dbdVar2;
    }

    @Override // dbd
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final at a() {
        return new at(this.a, this.b);
    }
}
