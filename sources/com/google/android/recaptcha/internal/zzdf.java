package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zzdf {
    public static final ek3 zza(Task task) {
        final mu2 a = m0f.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                e86 e86Var = lu2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((mu2) e86Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((s86) e86Var).cancel(null);
                } else {
                    ((mu2) e86Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
