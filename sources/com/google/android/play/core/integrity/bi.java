package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
class bi extends pbd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // pbd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // pbd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // pbd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // pbd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
