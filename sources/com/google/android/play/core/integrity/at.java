package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class at {
    private final gaf a;
    private final gaf b;

    public at(gaf gafVar, gaf gafVar2) {
        this.a = gafVar;
        this.b = gafVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, s9f s9fVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        s9fVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, s9fVar);
    }
}
