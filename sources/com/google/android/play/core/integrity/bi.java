package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
class bi extends obd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // obd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // obd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // obd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // obd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
