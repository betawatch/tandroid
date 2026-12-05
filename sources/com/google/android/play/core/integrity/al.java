package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class al implements ocd {
    private final scd a;
    private final scd b;
    private final scd c;

    public al(scd scdVar, scd scdVar2, scd scdVar3, scd scdVar4) {
        this.a = scdVar;
        this.b = scdVar2;
        this.c = scdVar3;
    }

    @Override // scd
    public final /* bridge */ /* synthetic */ Object a() {
        return new aj((Context) this.a.a(), (ndd) this.b.a(), ((au) this.c).a(), new i());
    }
}
