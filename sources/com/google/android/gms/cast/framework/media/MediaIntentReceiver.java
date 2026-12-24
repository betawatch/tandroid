package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
    private static final sr6 log = new sr6(TAG, null);

    private static lr9 getRemoteMediaClient(rg1 rg1Var) {
        if (rg1Var == null || !rg1Var.b()) {
            return null;
        }
        zkf.e("Must be called from the main thread.");
        return rg1Var.j;
    }

    private void seek(rg1 rg1Var, long j) {
        lr9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(rg1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new ca7(remoteMediaClient.a() + j));
    }

    private void togglePlayback(rg1 rg1Var) {
        lr9 remoteMediaClient = getRemoteMediaClient(rg1Var);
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
        xsa b;
        rra d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = ng1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(rra rraVar, long j) {
        if (rraVar instanceof rg1) {
            seek((rg1) rraVar, j);
        }
    }

    public void onReceiveActionMediaButton(rra rraVar, Intent intent) {
        if ((rraVar instanceof rg1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            zkf.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((rg1) rraVar);
            }
        }
    }

    public void onReceiveActionRewind(rra rraVar, long j) {
        if (rraVar instanceof rg1) {
            seek((rg1) rraVar, -j);
        }
    }

    public void onReceiveActionSkipNext(rra rraVar) {
        lr9 remoteMediaClient;
        if (!(rraVar instanceof rg1) || (remoteMediaClient = getRemoteMediaClient((rg1) rraVar)) == null || remoteMediaClient.n()) {
            return;
        }
        zkf.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            lr9.x(new vyd(remoteMediaClient, (byte) 2));
        } else {
            lr9.t();
        }
    }

    public void onReceiveActionSkipPrev(rra rraVar) {
        lr9 remoteMediaClient;
        if (!(rraVar instanceof rg1) || (remoteMediaClient = getRemoteMediaClient((rg1) rraVar)) == null || remoteMediaClient.n()) {
            return;
        }
        zkf.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            lr9.x(new vyd(remoteMediaClient, (byte) 1));
        } else {
            lr9.t();
        }
    }

    public void onReceiveActionTogglePlayback(rra rraVar) {
        if (rraVar instanceof rg1) {
            togglePlayback((rg1) rraVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
