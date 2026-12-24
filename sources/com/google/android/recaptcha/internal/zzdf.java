package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final kg3 zza(Task task) {
        final es2 a = uce.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                yz2 yz2Var = ds2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((es2) yz2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((t26) yz2Var).cancel(null);
                } else {
                    ((es2) yz2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
