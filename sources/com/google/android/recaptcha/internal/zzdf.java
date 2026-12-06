package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zzdf {
    public static final xf3 zza(Task task) {
        final qr2 a = a7e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                mz2 mz2Var = pr2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((qr2) mz2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((f06) mz2Var).cancel(null);
                } else {
                    ((qr2) mz2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
