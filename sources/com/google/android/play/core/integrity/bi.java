package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
class bi extends kjd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // kjd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // kjd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // kjd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // kjd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
