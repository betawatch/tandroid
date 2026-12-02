package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class bp implements bad {
    private final fad a;
    private final fad b;
    private final fad c;

    public bp(fad fadVar, fad fadVar2, fad fadVar3, fad fadVar4) {
        this.a = fadVar;
        this.b = fadVar2;
        this.c = fadVar3;
    }

    @Override // fad
    public final /* bridge */ /* synthetic */ Object a() {
        return new bn((Context) this.a.a(), (abd) this.b.a(), ((au) this.c).a(), new j());
    }
}
