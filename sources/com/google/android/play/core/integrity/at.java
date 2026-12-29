package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class at {
    private final z5g a;
    private final z5g b;

    public at(z5g z5gVar, z5g z5gVar2) {
        this.a = z5gVar;
        this.b = z5gVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, l5g l5gVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        l5gVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, l5gVar);
    }
}
