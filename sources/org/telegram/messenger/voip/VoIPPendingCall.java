package org.telegram.messenger.voip;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class VoIPPendingCall {
    private k5 accountInstance;
    private final Activity activity;
    private Handler handler;
    private q28 notificationCenter;
    private final m28 observer;
    private final Runnable releaseRunnable;
    private boolean released;
    private final long userId;
    private final boolean video;

    private VoIPPendingCall(Activity activity, long j, boolean z, long j2, k5 k5Var) {
        c03 c03Var = new c03(this, (byte) 6);
        this.observer = c03Var;
        xpe xpeVar = new xpe(this, (byte) 1);
        this.releaseRunnable = xpeVar;
        this.activity = activity;
        this.userId = j;
        this.video = z;
        this.accountInstance = k5Var;
        if (onConnectionStateUpdated(false)) {
            return;
        }
        q28 f = q28.f(aee.w0);
        this.notificationCenter = f;
        f.a(c03Var, q28.V1);
        Handler handler = new Handler(Looper.myLooper());
        this.handler = handler;
        handler.postDelayed(xpeVar, j2);
    }

    private boolean isAirplaneMode() {
        return Settings.System.getInt(this.activity.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    private boolean isConnected(k5 k5Var) {
        return ConnectionsManager.getInstance(k5Var.a).getConnectionState() == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, Object[] objArr) {
        if (i == q28.V1) {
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
        wp7 w1 = wp7.w1(this.accountInstance.a);
        TLRPC.User b2 = w1.b2(Long.valueOf(this.userId));
        if (b2 != null) {
            TLRPC.UserFull c2 = w1.c2(b2.id);
            wpe.m(b2, this.video, c2 != null && c2.video_calls_available, this.activity, c2, this.accountInstance);
        } else if (isAirplaneMode()) {
            wpe.m(null, this.video, false, this.activity, null, this.accountInstance);
        }
        release();
        return true;
    }

    public static VoIPPendingCall startOrSchedule(Activity activity, long j, boolean z, k5 k5Var) {
        return new VoIPPendingCall(activity, j, z, 1000L, k5Var);
    }

    public void release() {
        if (this.released) {
            return;
        }
        q28 q28Var = this.notificationCenter;
        if (q28Var != null) {
            q28Var.n(this.observer, q28.V1);
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(this.releaseRunnable);
        }
        this.released = true;
    }
}
