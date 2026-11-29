package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final bf3 zza(Task task) {
        final br2 a = z0e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                Object obj = ar2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((br2) obj).P(exception);
                } else if (task2.isCanceled()) {
                    ((ox5) obj).cancel(null);
                } else {
                    ((br2) obj).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
