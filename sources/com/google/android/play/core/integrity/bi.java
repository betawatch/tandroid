package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
class bi extends qad {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // qad
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // qad
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // qad
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // qad
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
