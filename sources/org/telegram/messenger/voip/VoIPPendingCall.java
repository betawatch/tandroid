package org.telegram.messenger.voip;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class VoIPPendingCall {
    private l5 accountInstance;
    private final Activity activity;
    private Handler handler;
    private jq7 notificationCenter;
    private final fq7 observer;
    private final Runnable releaseRunnable;
    private boolean released;
    private final long userId;
    private final boolean video;

    private VoIPPendingCall(Activity activity, long j, boolean z, long j2, l5 l5Var) {
        yu2 yu2Var = new yu2(this, (byte) 6);
        this.observer = yu2Var;
        fpf fpfVar = new fpf(this, (byte) 8);
        this.releaseRunnable = fpfVar;
        this.activity = activity;
        this.userId = j;
        this.video = z;
        this.accountInstance = l5Var;
        if (onConnectionStateUpdated(false)) {
            return;
        }
        jq7 f = jq7.f(yhf.w0);
        this.notificationCenter = f;
        f.a(yu2Var, jq7.V1);
        Handler handler = new Handler(Looper.myLooper());
        this.handler = handler;
        handler.postDelayed(fpfVar, j2);
    }

    private boolean isAirplaneMode() {
        return Settings.System.getInt(this.activity.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    private boolean isConnected(l5 l5Var) {
        return ConnectionsManager.getInstance(l5Var.a).getConnectionState() == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, Object[] objArr) {
        if (i == jq7.V1) {
            onConnectionStateUpdated(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        onConnectionStateUpdated(true);
    }

    private boolean onConnectionStateUpdated(boolean z) {
        if (this.released || !(z || isConnected(this.accountInstance) || isAirplaneMode())) {
            return false;
        }
        rd7 w1 = rd7.w1(this.accountInstance.a);
        w8d b2 = w1.b2(Long.valueOf(this.userId));
        if (b2 != null) {
            x8d c2 = w1.c2(b2.id);
            efi.m(b2, this.video, c2 != null && c2.video_calls_available, this.activity, c2, this.accountInstance);
        } else if (isAirplaneMode()) {
            efi.m(null, this.video, false, this.activity, null, this.accountInstance);
        }
        release();
        return true;
    }

    public static VoIPPendingCall startOrSchedule(Activity activity, long j, boolean z, l5 l5Var) {
        return new VoIPPendingCall(activity, j, z, 1000L, l5Var);
    }

    public void release() {
        if (this.released) {
            return;
        }
        jq7 jq7Var = this.notificationCenter;
        if (jq7Var != null) {
            jq7Var.n(this.observer, jq7.V1);
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(this.releaseRunnable);
        }
        this.released = true;
    }
}
