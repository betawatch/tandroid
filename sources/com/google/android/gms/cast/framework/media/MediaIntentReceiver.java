package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
    private static final ii6 log = new ii6(TAG, null);

    private static ef9 getRemoteMediaClient(me1 me1Var) {
        if (me1Var == null || !me1Var.b()) {
            return null;
        }
        u2f.e("Must be called from the main thread.");
        return me1Var.j;
    }

    private void seek(me1 me1Var, long j) {
        ef9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(me1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new o07(remoteMediaClient.a() + j));
    }

    private void togglePlayback(me1 me1Var) {
        ef9 remoteMediaClient = getRemoteMediaClient(me1Var);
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
        nfa b;
        hea d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = ie1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(hea heaVar, long j) {
        if (heaVar instanceof me1) {
            seek((me1) heaVar, j);
        }
    }

    public void onReceiveActionMediaButton(hea heaVar, Intent intent) {
        if ((heaVar instanceof me1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            u2f.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((me1) heaVar);
            }
        }
    }

    public void onReceiveActionRewind(hea heaVar, long j) {
        if (heaVar instanceof me1) {
            seek((me1) heaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(hea heaVar) {
        ef9 remoteMediaClient;
        if (!(heaVar instanceof me1) || (remoteMediaClient = getRemoteMediaClient((me1) heaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        u2f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            ef9.x(new hhd(remoteMediaClient, (byte) 2));
        } else {
            ef9.t();
        }
    }

    public void onReceiveActionSkipPrev(hea heaVar) {
        ef9 remoteMediaClient;
        if (!(heaVar instanceof me1) || (remoteMediaClient = getRemoteMediaClient((me1) heaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        u2f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            ef9.x(new hhd(remoteMediaClient, (byte) 1));
        } else {
            ef9.t();
        }
    }

    public void onReceiveActionTogglePlayback(hea heaVar) {
        if (heaVar instanceof me1) {
            togglePlayback((me1) heaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
