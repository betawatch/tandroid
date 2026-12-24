package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
class bi extends atd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // atd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // atd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // atd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // atd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
