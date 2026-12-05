package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final rf3 zza(Task task) {
        final mr2 a = v6e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                hz2 hz2Var = lr2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((mr2) hz2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((a06) hz2Var).cancel(null);
                } else {
                    ((mr2) hz2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
