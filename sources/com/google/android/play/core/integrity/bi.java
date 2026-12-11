package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
class bi extends vdd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // vdd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // vdd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // vdd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // vdd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
