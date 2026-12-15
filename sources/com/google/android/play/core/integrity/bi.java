package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
class bi extends agd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // agd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // agd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // agd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // agd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
