package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class at {
    private final ycd a;
    private final ycd b;

    public at(ycd ycdVar, ycd ycdVar2) {
        this.a = ycdVar;
        this.b = ycdVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, kcd kcdVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        kcdVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, kcdVar);
    }
}
