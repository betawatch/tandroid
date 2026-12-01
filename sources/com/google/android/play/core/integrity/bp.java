package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bp implements aad {
    private final ead a;
    private final ead b;
    private final ead c;

    public bp(ead eadVar, ead eadVar2, ead eadVar3, ead eadVar4) {
        this.a = eadVar;
        this.b = eadVar2;
        this.c = eadVar3;
    }

    @Override // ead
    public final /* bridge */ /* synthetic */ Object a() {
        return new bn((Context) this.a.a(), (zad) this.b.a(), ((au) this.c).a(), new j());
    }
}
