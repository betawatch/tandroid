package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final bg3 zza(Task task) {
        final vr2 a = t7e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                Object obj = ur2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((vr2) obj).P(exception);
                } else if (task2.isCanceled()) {
                    ((j16) obj).cancel(null);
                } else {
                    ((vr2) obj).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
