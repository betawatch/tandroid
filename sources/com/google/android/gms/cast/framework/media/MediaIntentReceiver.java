package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
    private static final ph6 log = new ph6(TAG, null);

    private static oe9 getRemoteMediaClient(ae1 ae1Var) {
        if (ae1Var == null || !ae1Var.b()) {
            return null;
        }
        w1f.e("Must be called from the main thread.");
        return ae1Var.j;
    }

    private void seek(ae1 ae1Var, long j) {
        oe9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(ae1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new wz6(remoteMediaClient.a() + j));
    }

    private void togglePlayback(ae1 ae1Var) {
        oe9 remoteMediaClient = getRemoteMediaClient(ae1Var);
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
        yea b;
        sda d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = wd1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(sda sdaVar, long j) {
        if (sdaVar instanceof ae1) {
            seek((ae1) sdaVar, j);
        }
    }

    public void onReceiveActionMediaButton(sda sdaVar, Intent intent) {
        if ((sdaVar instanceof ae1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            w1f.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((ae1) sdaVar);
            }
        }
    }

    public void onReceiveActionRewind(sda sdaVar, long j) {
        if (sdaVar instanceof ae1) {
            seek((ae1) sdaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(sda sdaVar) {
        oe9 remoteMediaClient;
        if (!(sdaVar instanceof ae1) || (remoteMediaClient = getRemoteMediaClient((ae1) sdaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        w1f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            oe9.x(new igd(remoteMediaClient, (byte) 2));
        } else {
            oe9.t();
        }
    }

    public void onReceiveActionSkipPrev(sda sdaVar) {
        oe9 remoteMediaClient;
        if (!(sdaVar instanceof ae1) || (remoteMediaClient = getRemoteMediaClient((ae1) sdaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        w1f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            oe9.x(new igd(remoteMediaClient, (byte) 1));
        } else {
            oe9.t();
        }
    }

    public void onReceiveActionTogglePlayback(sda sdaVar) {
        if (sdaVar instanceof ae1) {
            togglePlayback((ae1) sdaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
