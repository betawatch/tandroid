package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class at {
    private final v7d a;
    private final v7d b;

    public at(v7d v7dVar, v7d v7dVar2) {
        this.a = v7dVar;
        this.b = v7dVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, h7d h7dVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        h7dVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, h7dVar);
    }
}
