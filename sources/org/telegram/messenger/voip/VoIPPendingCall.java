package org.telegram.messenger.voip;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class VoIPPendingCall {
    private k5 accountInstance;
    private final Activity activity;
    private Handler handler;
    private e38 notificationCenter;
    private final a38 observer;
    private final Runnable releaseRunnable;
    private boolean released;
    private final long userId;
    private final boolean video;

    private VoIPPendingCall(Activity activity, long j, boolean z, long j2, k5 k5Var) {
        d03 d03Var = new d03(this, (byte) 6);
        this.observer = d03Var;
        mre mreVar = new mre(this, (byte) 1);
        this.releaseRunnable = mreVar;
        this.activity = activity;
        this.userId = j;
        this.video = z;
        this.accountInstance = k5Var;
        if (onConnectionStateUpdated(false)) {
            return;
        }
        e38 f = e38.f(mfe.w0);
        this.notificationCenter = f;
        f.a(d03Var, e38.V1);
        Handler handler = new Handler(Looper.myLooper());
        this.handler = handler;
        handler.postDelayed(mreVar, j2);
    }

    private boolean isAirplaneMode() {
        return Settings.System.getInt(this.activity.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    private boolean isConnected(k5 k5Var) {
        return ConnectionsManager.getInstance(k5Var.a).getConnectionState() == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, Object[] objArr) {
        if (i == e38.V1) {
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
        kq7 w1 = kq7.w1(this.accountInstance.a);
        TLRPC.User b2 = w1.b2(Long.valueOf(this.userId));
        if (b2 != null) {
            TLRPC.UserFull c2 = w1.c2(b2.id);
            lre.m(b2, this.video, c2 != null && c2.video_calls_available, this.activity, c2, this.accountInstance);
        } else if (isAirplaneMode()) {
            lre.m(null, this.video, false, this.activity, null, this.accountInstance);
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
        e38 e38Var = this.notificationCenter;
        if (e38Var != null) {
            e38Var.n(this.observer, e38.V1);
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(this.releaseRunnable);
        }
        this.released = true;
    }
}
