package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
