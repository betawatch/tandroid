package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
final class at {
    private final zid a;
    private final zid b;

    public at(zid zidVar, zid zidVar2) {
        this.a = zidVar;
        this.b = zidVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, lid lidVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        lidVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, lidVar);
    }
}
