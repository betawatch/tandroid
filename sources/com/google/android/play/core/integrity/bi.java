package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
class bi extends jdd {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // jdd
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // jdd
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // jdd
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // jdd
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
