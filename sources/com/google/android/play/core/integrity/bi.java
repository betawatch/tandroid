package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
class bi extends ddd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // ddd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // ddd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // ddd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // ddd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
