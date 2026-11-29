package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
    private static final hg6 log = new hg6(TAG, null);

    private static nc9 getRemoteMediaClient(ne1 ne1Var) {
        if (ne1Var == null || !ne1Var.b()) {
            return null;
        }
        hze.e("Must be called from the main thread.");
        return ne1Var.j;
    }

    private void seek(ne1 ne1Var, long j) {
        nc9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(ne1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new py6(remoteMediaClient.a() + j));
    }

    private void togglePlayback(ne1 ne1Var) {
        nc9 remoteMediaClient = getRemoteMediaClient(ne1Var);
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
        uca b;
        oba d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = je1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(oba obaVar, long j) {
        if (obaVar instanceof ne1) {
            seek((ne1) obaVar, j);
        }
    }

    public void onReceiveActionMediaButton(oba obaVar, Intent intent) {
        if ((obaVar instanceof ne1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            hze.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((ne1) obaVar);
            }
        }
    }

    public void onReceiveActionRewind(oba obaVar, long j) {
        if (obaVar instanceof ne1) {
            seek((ne1) obaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(oba obaVar) {
        nc9 remoteMediaClient;
        if (!(obaVar instanceof ne1) || (remoteMediaClient = getRemoteMediaClient((ne1) obaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        hze.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            nc9.x(new zdd(remoteMediaClient, (byte) 2));
        } else {
            nc9.t();
        }
    }

    public void onReceiveActionSkipPrev(oba obaVar) {
        nc9 remoteMediaClient;
        if (!(obaVar instanceof ne1) || (remoteMediaClient = getRemoteMediaClient((ne1) obaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        hze.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            nc9.x(new zdd(remoteMediaClient, (byte) 1));
        } else {
            nc9.t();
        }
    }

    public void onReceiveActionTogglePlayback(oba obaVar) {
        if (obaVar instanceof ne1) {
            togglePlayback((ne1) obaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
