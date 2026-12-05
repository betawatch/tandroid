package com.google.android.play.core.integrity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class au implements ocd {
    private final scd a;
    private final scd b;

    public au(scd scdVar, scd scdVar2) {
        this.a = scdVar;
        this.b = scdVar2;
    }

    @Override // scd
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final at a() {
        return new at(this.a, this.b);
    }
}
