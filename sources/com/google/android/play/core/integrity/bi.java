package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
class bi extends aeg {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // aeg
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // aeg
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // aeg
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // aeg
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
