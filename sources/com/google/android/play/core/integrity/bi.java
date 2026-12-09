package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
class bi extends ced {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // ced
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // ced
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // ced
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // ced
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
