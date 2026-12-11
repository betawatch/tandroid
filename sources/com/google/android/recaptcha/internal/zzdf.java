package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zzdf {
    public static final ag3 zza(Task task) {
        final ur2 a = m7e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                oz2 oz2Var = tr2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((ur2) oz2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((h16) oz2Var).cancel(null);
                } else {
                    ((ur2) oz2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
