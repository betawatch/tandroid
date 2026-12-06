package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
    private static final zi6 log = new zi6(TAG, null);

    private static vg9 getRemoteMediaClient(se1 se1Var) {
        if (se1Var == null || !se1Var.b()) {
            return null;
        }
        r4f.e("Must be called from the main thread.");
        return se1Var.j;
    }

    private void seek(se1 se1Var, long j) {
        vg9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(se1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new g17(remoteMediaClient.a() + j));
    }

    private void togglePlayback(se1 se1Var) {
        vg9 remoteMediaClient = getRemoteMediaClient(se1Var);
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
        gha b;
        aga d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = oe1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(aga agaVar, long j) {
        if (agaVar instanceof se1) {
            seek((se1) agaVar, j);
        }
    }

    public void onReceiveActionMediaButton(aga agaVar, Intent intent) {
        if ((agaVar instanceof se1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            r4f.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((se1) agaVar);
            }
        }
    }

    public void onReceiveActionRewind(aga agaVar, long j) {
        if (agaVar instanceof se1) {
            seek((se1) agaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(aga agaVar) {
        vg9 remoteMediaClient;
        if (!(agaVar instanceof se1) || (remoteMediaClient = getRemoteMediaClient((se1) agaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        r4f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            vg9.x(new cjd(remoteMediaClient, (byte) 2));
        } else {
            vg9.t();
        }
    }

    public void onReceiveActionSkipPrev(aga agaVar) {
        vg9 remoteMediaClient;
        if (!(agaVar instanceof se1) || (remoteMediaClient = getRemoteMediaClient((se1) agaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        r4f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            vg9.x(new cjd(remoteMediaClient, (byte) 1));
        } else {
            vg9.t();
        }
    }

    public void onReceiveActionTogglePlayback(aga agaVar) {
        if (agaVar instanceof se1) {
            togglePlayback((se1) agaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
