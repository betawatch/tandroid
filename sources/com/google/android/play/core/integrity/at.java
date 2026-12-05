package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class at {
    private final scd a;
    private final scd b;

    public at(scd scdVar, scd scdVar2) {
        this.a = scdVar;
        this.b = scdVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, ecd ecdVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        ecdVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, ecdVar);
    }
}
