package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
class bi extends gcf {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // gcf
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // gcf
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // gcf
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // gcf
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
