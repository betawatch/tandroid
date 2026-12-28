package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
class bi extends q2g {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // q2g
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // q2g
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // q2g
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // q2g
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
