package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
