package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
    private static final zk6 log = new zk6(TAG, null);

    private static ri9 getRemoteMediaClient(af1 af1Var) {
        if (af1Var == null || !af1Var.b()) {
            return null;
        }
        z6f.e("Must be called from the main thread.");
        return af1Var.j;
    }

    private void seek(af1 af1Var, long j) {
        ri9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(af1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new s27(remoteMediaClient.a() + j));
    }

    private void togglePlayback(af1 af1Var) {
        ri9 remoteMediaClient = getRemoteMediaClient(af1Var);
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
        dja b;
        xha d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = we1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(xha xhaVar, long j) {
        if (xhaVar instanceof af1) {
            seek((af1) xhaVar, j);
        }
    }

    public void onReceiveActionMediaButton(xha xhaVar, Intent intent) {
        if ((xhaVar instanceof af1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            z6f.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((af1) xhaVar);
            }
        }
    }

    public void onReceiveActionRewind(xha xhaVar, long j) {
        if (xhaVar instanceof af1) {
            seek((af1) xhaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(xha xhaVar) {
        ri9 remoteMediaClient;
        if (!(xhaVar instanceof af1) || (remoteMediaClient = getRemoteMediaClient((af1) xhaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        z6f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            ri9.x(new hld(remoteMediaClient, (byte) 2));
        } else {
            ri9.t();
        }
    }

    public void onReceiveActionSkipPrev(xha xhaVar) {
        ri9 remoteMediaClient;
        if (!(xhaVar instanceof af1) || (remoteMediaClient = getRemoteMediaClient((af1) xhaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        z6f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            ri9.x(new hld(remoteMediaClient, (byte) 1));
        } else {
            ri9.t();
        }
    }

    public void onReceiveActionTogglePlayback(xha xhaVar) {
        if (xhaVar instanceof af1) {
            togglePlayback((af1) xhaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
