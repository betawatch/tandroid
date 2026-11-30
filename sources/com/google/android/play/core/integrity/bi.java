package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
class bi extends m9d {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // m9d
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // m9d
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // m9d
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // m9d
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
