package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
class bi extends yfd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // yfd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // yfd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // yfd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // yfd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
