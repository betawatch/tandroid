package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
abstract class y {
    private final String b;
    private final long c;
    private boolean e;
    private final u6g a = new u6g("IntegrityDialogWrapper");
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
            u6g u6gVar = this.a;
            Object[] objArr = {Integer.valueOf(i)};
            u6gVar.getClass();
            if (Log.isLoggable("PlayCore", 3)) {
                Log.d("PlayCore", u6g.d(u6gVar.a, "checkAndShowDialog(%s)", objArr));
            }
            Bundle i2 = y69.i(i, "dialog.intent.type");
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
