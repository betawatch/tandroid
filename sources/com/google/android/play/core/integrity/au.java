package com.google.android.play.core.integrity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class au implements lfd {
    private final pfd a;
    private final pfd b;

    public au(pfd pfdVar, pfd pfdVar2) {
        this.a = pfdVar;
        this.b = pfdVar2;
    }

    @Override // pfd
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final at a() {
        return new at(this.a, this.b);
    }
}
