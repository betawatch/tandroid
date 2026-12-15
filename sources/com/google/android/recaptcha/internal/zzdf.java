package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final ng3 zza(Task task) {
        final gs2 a = w9e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                b03 b03Var = fs2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((gs2) b03Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((g26) b03Var).cancel(null);
                } else {
                    ((gs2) b03Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
