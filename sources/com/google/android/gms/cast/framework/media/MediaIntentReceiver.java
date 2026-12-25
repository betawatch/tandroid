package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class MediaIntentReceiver extends BroadcastReceiver {
    public static final String ACTION_DISCONNECT = "com.google.android.gms.cast.framework.action.DISCONNECT";
    public static final String ACTION_FORWARD = "com.google.android.gms.cast.framework.action.FORWARD";
    public static final String ACTION_REWIND = "com.google.android.gms.cast.framework.action.REWIND";
    public static final String ACTION_SKIP_NEXT = "com.google.android.gms.cast.framework.action.SKIP_NEXT";
    public static final String ACTION_SKIP_PREV = "com.google.android.gms.cast.framework.action.SKIP_PREV";
    public static final String ACTION_STOP_CASTING = "com.google.android.gms.cast.framework.action.STOP_CASTING";
    public static final String ACTION_TOGGLE_PLAYBACK = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK";
    public static final String EXTRA_SKIP_STEP_MS = "googlecast-extra_skip_step_ms";
    private static final String TAG = "MediaIntentReceiver";
    private static final pr6 log = new pr6(TAG, null);

    private static lq9 getRemoteMediaClient(pg1 pg1Var) {
        if (pg1Var == null || !pg1Var.b()) {
            return null;
        }
        rjf.e("Must be called from the main thread.");
        return pg1Var.j;
    }

    private void seek(pg1 pg1Var, long j) {
        lq9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(pg1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new n97(remoteMediaClient.a() + j));
    }

    private void togglePlayback(pg1 pg1Var) {
        lq9 remoteMediaClient = getRemoteMediaClient(pg1Var);
        if (remoteMediaClient == null) {
            return;
        }
        remoteMediaClient.r();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        xra b;
        rqa d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = lg1.c(context).b()).d()) == null) {
            return;
        }
        switch (action.hashCode()) {
            case -1699820260:
                if (action.equals(ACTION_REWIND)) {
                    onReceiveActionRewind(d, intent.getLongExtra(EXTRA_SKIP_STEP_MS, 0L));
                    return;
                }
                break;
            case -945151566:
                if (action.equals(ACTION_SKIP_NEXT)) {
                    onReceiveActionSkipNext(d);
                    return;
                }
                break;
            case -945080078:
                if (action.equals(ACTION_SKIP_PREV)) {
                    onReceiveActionSkipPrev(d);
                    return;
                }
                break;
            case -668151673:
                if (action.equals(ACTION_STOP_CASTING)) {
                    b.b(true);
                    return;
                }
                break;
            case -124479363:
                if (action.equals(ACTION_DISCONNECT)) {
                    b.b(false);
                    return;
                }
                break;
            case 235550565:
                if (action.equals(ACTION_TOGGLE_PLAYBACK)) {
                    onReceiveActionTogglePlayback(d);
                    return;
                }
                break;
            case 1362116196:
                if (action.equals(ACTION_FORWARD)) {
                    onReceiveActionForward(d, intent.getLongExtra(EXTRA_SKIP_STEP_MS, 0L));
                    return;
                }
                break;
            case 1997055314:
                if (action.equals("android.intent.action.MEDIA_BUTTON")) {
                    onReceiveActionMediaButton(d, intent);
                    return;
                }
                break;
        }
        onReceiveOtherAction(context, action, intent);
    }

    public void onReceiveActionForward(rqa rqaVar, long j) {
        if (rqaVar instanceof pg1) {
            seek((pg1) rqaVar, j);
        }
    }

    public void onReceiveActionMediaButton(rqa rqaVar, Intent intent) {
        if ((rqaVar instanceof pg1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            rjf.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((pg1) rqaVar);
            }
        }
    }

    public void onReceiveActionRewind(rqa rqaVar, long j) {
        if (rqaVar instanceof pg1) {
            seek((pg1) rqaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(rqa rqaVar) {
        lq9 remoteMediaClient;
        if (!(rqaVar instanceof pg1) || (remoteMediaClient = getRemoteMediaClient((pg1) rqaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        rjf.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            lq9.x(new mxd(remoteMediaClient, (byte) 2));
        } else {
            lq9.t();
        }
    }

    public void onReceiveActionSkipPrev(rqa rqaVar) {
        lq9 remoteMediaClient;
        if (!(rqaVar instanceof pg1) || (remoteMediaClient = getRemoteMediaClient((pg1) rqaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        rjf.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            lq9.x(new mxd(remoteMediaClient, (byte) 1));
        } else {
            lq9.t();
        }
    }

    public void onReceiveActionTogglePlayback(rqa rqaVar) {
        if (rqaVar instanceof pg1) {
            togglePlayback((pg1) rqaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
