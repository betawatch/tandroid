package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
class bi extends obd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // obd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // obd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // obd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // obd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
