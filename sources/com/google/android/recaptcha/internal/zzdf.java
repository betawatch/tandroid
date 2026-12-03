package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final rf3 zza(Task task) {
        final lr2 a = f5e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                hz2 hz2Var = kr2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((lr2) hz2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((oz5) hz2Var).cancel(null);
                } else {
                    ((lr2) hz2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
