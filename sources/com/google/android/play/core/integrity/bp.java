package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bp implements zad {
    private final dbd a;
    private final dbd b;
    private final dbd c;

    public bp(dbd dbdVar, dbd dbdVar2, dbd dbdVar3, dbd dbdVar4) {
        this.a = dbdVar;
        this.b = dbdVar2;
        this.c = dbdVar3;
    }

    @Override // dbd
    public final /* bridge */ /* synthetic */ Object a() {
        return new bn((Context) this.a.a(), (ybd) this.b.a(), ((au) this.c).a(), new j());
    }
}
