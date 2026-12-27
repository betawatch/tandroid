package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bp implements rbf {
    private final vbf a;
    private final vbf b;
    private final vbf c;

    public bp(vbf vbfVar, vbf vbfVar2, vbf vbfVar3, vbf vbfVar4) {
        this.a = vbfVar;
        this.b = vbfVar2;
        this.c = vbfVar3;
    }

    @Override // vbf
    public final /* bridge */ /* synthetic */ Object a() {
        return new bn((Context) this.a.a(), (qcf) this.b.a(), ((au) this.c).a(), new j());
    }
}
