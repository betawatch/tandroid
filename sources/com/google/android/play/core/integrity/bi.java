package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
class bi extends wfd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // wfd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // wfd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // wfd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // wfd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
