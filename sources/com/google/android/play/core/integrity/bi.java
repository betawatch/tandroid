package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
class bi extends u7d {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // u7d
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // u7d
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // u7d
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // u7d
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
