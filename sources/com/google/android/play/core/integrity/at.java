package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class at {
    private final psd a;
    private final psd b;

    public at(psd psdVar, psd psdVar2) {
        this.a = psdVar;
        this.b = psdVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, bsd bsdVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        bsdVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, bsdVar);
    }
}
