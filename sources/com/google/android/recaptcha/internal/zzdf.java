package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final wj3 zza(Task task) {
        final fu2 a = sjg.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                b23 b23Var = eu2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((fu2) b23Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((l86) b23Var).cancel(null);
                } else {
                    ((fu2) b23Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
