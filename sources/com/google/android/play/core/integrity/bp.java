package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bp implements x8d {
    private final b9d a;
    private final b9d b;
    private final b9d c;

    public bp(b9d b9dVar, b9d b9dVar2, b9d b9dVar3, b9d b9dVar4) {
        this.a = b9dVar;
        this.b = b9dVar2;
        this.c = b9dVar3;
    }

    @Override // b9d
    public final /* bridge */ /* synthetic */ Object a() {
        return new bn((Context) this.a.a(), (w9d) this.b.a(), ((au) this.c).a(), new j());
    }
}
