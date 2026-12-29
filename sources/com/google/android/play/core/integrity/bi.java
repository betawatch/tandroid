package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
class bi extends k6g {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // k6g
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // k6g
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // k6g
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // k6g
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
