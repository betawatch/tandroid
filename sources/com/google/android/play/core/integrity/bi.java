package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
class bi extends rrd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // rrd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // rrd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // rrd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // rrd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
