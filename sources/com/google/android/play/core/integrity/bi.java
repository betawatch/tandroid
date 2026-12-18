package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
class bi extends mqd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // mqd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // mqd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // mqd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // mqd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
