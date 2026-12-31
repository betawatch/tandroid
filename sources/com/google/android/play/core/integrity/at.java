package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class at {
    private final pdg a;
    private final pdg b;

    public at(pdg pdgVar, pdg pdgVar2) {
        this.a = pdgVar;
        this.b = pdgVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, bdg bdgVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        bdgVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, bdgVar);
    }
}
