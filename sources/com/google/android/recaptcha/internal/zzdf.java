package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zzdf {
    public static final ie3 zza(Task task) {
        final gp2 a = yoh.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                uw2 uw2Var = fp2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((gp2) uw2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((jx5) uw2Var).cancel(null);
                } else {
                    ((gp2) uw2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
