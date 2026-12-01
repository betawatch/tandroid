package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
class bi extends pad {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // pad
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // pad
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // pad
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // pad
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
