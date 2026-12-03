package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class bp implements abd {
    private final ebd a;
    private final ebd b;
    private final ebd c;

    public bp(ebd ebdVar, ebd ebdVar2, ebd ebdVar3, ebd ebdVar4) {
        this.a = ebdVar;
        this.b = ebdVar2;
        this.c = ebdVar3;
    }

    @Override // ebd
    public final /* bridge */ /* synthetic */ Object a() {
        return new bn((Context) this.a.a(), (zbd) this.b.a(), ((au) this.c).a(), new j());
    }
}
