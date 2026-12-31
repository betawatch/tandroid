package org.telegram.messenger.voip;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class VoIPPendingCall {
    private l5 accountInstance;
    private final Activity activity;
    private Handler handler;
    private ws7 notificationCenter;
    private final ss7 observer;
    private final Runnable releaseRunnable;
    private boolean released;
    private final long userId;
    private final boolean video;

    private VoIPPendingCall(Activity activity, long j, boolean z, long j2, l5 l5Var) {
        wv2 wv2Var = new wv2(this, (byte) 6);
        this.observer = wv2Var;
        tof tofVar = new tof(this, (byte) 9);
        this.releaseRunnable = tofVar;
        this.activity = activity;
        this.userId = j;
        this.video = z;
        this.accountInstance = l5Var;
        if (onConnectionStateUpdated(false)) {
            return;
        }
        ws7 f = ws7.f(zhf.w0);
        this.notificationCenter = f;
        f.a(wv2Var, ws7.V1);
        Handler handler = new Handler(Looper.myLooper());
        this.handler = handler;
        handler.postDelayed(tofVar, j2);
    }

    private boolean isAirplaneMode() {
        return Settings.System.getInt(this.activity.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    private boolean isConnected(l5 l5Var) {
        return ConnectionsManager.getInstance(l5Var.a).getConnectionState() == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, Object[] objArr) {
        if (i == ws7.V1) {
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
        gg7 w1 = gg7.w1(this.accountInstance.a);
        s8d b2 = w1.b2(Long.valueOf(this.userId));
        if (b2 != null) {
            t8d c2 = w1.c2(b2.id);
            pei.m(b2, this.video, c2 != null && c2.video_calls_available, this.activity, c2, this.accountInstance);
        } else if (isAirplaneMode()) {
            pei.m(null, this.video, false, this.activity, null, this.accountInstance);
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
        ws7 ws7Var = this.notificationCenter;
        if (ws7Var != null) {
            ws7Var.n(this.observer, ws7.V1);
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(this.releaseRunnable);
        }
        this.released = true;
    }
}
