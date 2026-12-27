package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
    private static final lr6 log = new lr6(TAG, null);

    private static fr9 getRemoteMediaClient(lg1 lg1Var) {
        if (lg1Var == null || !lg1Var.b()) {
            return null;
        }
        g4h.e("Must be called from the main thread.");
        return lg1Var.j;
    }

    private void seek(lg1 lg1Var, long j) {
        fr9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(lg1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new u97(remoteMediaClient.a() + j));
    }

    private void togglePlayback(lg1 lg1Var) {
        fr9 remoteMediaClient = getRemoteMediaClient(lg1Var);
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
        psa b;
        jra d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = hg1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(jra jraVar, long j) {
        if (jraVar instanceof lg1) {
            seek((lg1) jraVar, j);
        }
    }

    public void onReceiveActionMediaButton(jra jraVar, Intent intent) {
        if ((jraVar instanceof lg1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            g4h.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((lg1) jraVar);
            }
        }
    }

    public void onReceiveActionRewind(jra jraVar, long j) {
        if (jraVar instanceof lg1) {
            seek((lg1) jraVar, -j);
        }
    }

    public void onReceiveActionSkipNext(jra jraVar) {
        fr9 remoteMediaClient;
        if (!(jraVar instanceof lg1) || (remoteMediaClient = getRemoteMediaClient((lg1) jraVar)) == null || remoteMediaClient.n()) {
            return;
        }
        g4h.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            fr9.x(new cif(remoteMediaClient, (byte) 2));
        } else {
            fr9.t();
        }
    }

    public void onReceiveActionSkipPrev(jra jraVar) {
        fr9 remoteMediaClient;
        if (!(jraVar instanceof lg1) || (remoteMediaClient = getRemoteMediaClient((lg1) jraVar)) == null || remoteMediaClient.n()) {
            return;
        }
        g4h.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            fr9.x(new cif(remoteMediaClient, (byte) 1));
        } else {
            fr9.t();
        }
    }

    public void onReceiveActionTogglePlayback(jra jraVar) {
        if (jraVar instanceof lg1) {
            togglePlayback((lg1) jraVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
