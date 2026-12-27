package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class at {
    private final vbf a;
    private final vbf b;

    public at(vbf vbfVar, vbf vbfVar2) {
        this.a = vbfVar;
        this.b = vbfVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, hbf hbfVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        hbfVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, hbfVar);
    }
}
