package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
abstract class y {
    private final String b;
    private final long c;
    private boolean e;
    private final qcf a = new qcf("IntegrityDialogWrapper");
    private final Object d = new Object();

    public y(String str, long j) {
        this.b = str;
        this.c = j;
    }

    public final Task a(Activity activity, int i) {
        synchronized (this.d) {
            if (this.e) {
                return Tasks.forResult(0);
            }
            this.e = true;
            qcf qcfVar = this.a;
            Object[] objArr = {Integer.valueOf(i)};
            qcfVar.getClass();
            if (Log.isLoggable("PlayCore", 3)) {
                Log.d("PlayCore", qcf.d(qcfVar.a, "checkAndShowDialog(%s)", objArr));
            }
            Bundle i2 = de9.i(i, "dialog.intent.type");
            i2.putString("package.name", this.b);
            i2.putInt("playcore.integrity.version.major", 1);
            i2.putInt("playcore.integrity.version.minor", 4);
            i2.putInt("playcore.integrity.version.patch", 0);
            i2.putLong("request.token.sid", this.c);
            return b(activity, i2);
        }
    }

    public abstract Task b(Activity activity, Bundle bundle);
}
