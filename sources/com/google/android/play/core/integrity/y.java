package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
abstract class y {
    private final String b;
    private final long c;
    private boolean e;
    private final keg a = new keg("IntegrityDialogWrapper");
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
            keg kegVar = this.a;
            Object[] objArr = {Integer.valueOf(i)};
            kegVar.getClass();
            if (Log.isLoggable("PlayCore", 3)) {
                Log.d("PlayCore", keg.d(kegVar.a, "checkAndShowDialog(%s)", objArr));
            }
            Bundle h = dd8.h(i, "dialog.intent.type");
            h.putString("package.name", this.b);
            h.putInt("playcore.integrity.version.major", 1);
            h.putInt("playcore.integrity.version.minor", 4);
            h.putInt("playcore.integrity.version.patch", 0);
            h.putLong("request.token.sid", this.c);
            return b(activity, h);
        }
    }

    public abstract Task b(Activity activity, Bundle bundle);
}
