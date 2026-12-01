package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
final class at {
    private final fad a;
    private final fad b;

    public at(fad fadVar, fad fadVar2) {
        this.a = fadVar;
        this.b = fadVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, r9d r9dVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        r9dVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, r9dVar);
    }
}
