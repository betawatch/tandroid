package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bp implements jfd {
    private final nfd a;
    private final nfd b;
    private final nfd c;

    public bp(nfd nfdVar, nfd nfdVar2, nfd nfdVar3, nfd nfdVar4) {
        this.a = nfdVar;
        this.b = nfdVar2;
        this.c = nfdVar3;
    }

    @Override // nfd
    public final /* bridge */ /* synthetic */ Object a() {
        return new bn((Context) this.a.a(), (igd) this.b.a(), ((au) this.c).a(), new j());
    }
}
