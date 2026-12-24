package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
    private static final ql6 log = new ql6(TAG, null);

    private static sk9 getRemoteMediaClient(we1 we1Var) {
        if (we1Var == null || !we1Var.b()) {
            return null;
        }
        raf.e("Must be called from the main thread.");
        return we1Var.j;
    }

    private void seek(we1 we1Var, long j) {
        sk9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(we1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new b47(remoteMediaClient.a() + j));
    }

    private void togglePlayback(we1 we1Var) {
        sk9 remoteMediaClient = getRemoteMediaClient(we1Var);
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
        fla b;
        zja d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = se1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(zja zjaVar, long j) {
        if (zjaVar instanceof we1) {
            seek((we1) zjaVar, j);
        }
    }

    public void onReceiveActionMediaButton(zja zjaVar, Intent intent) {
        if ((zjaVar instanceof we1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            raf.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((we1) zjaVar);
            }
        }
    }

    public void onReceiveActionRewind(zja zjaVar, long j) {
        if (zjaVar instanceof we1) {
            seek((we1) zjaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(zja zjaVar) {
        sk9 remoteMediaClient;
        if (!(zjaVar instanceof we1) || (remoteMediaClient = getRemoteMediaClient((we1) zjaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        raf.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            sk9.x(new cpd(remoteMediaClient, (byte) 2));
        } else {
            sk9.t();
        }
    }

    public void onReceiveActionSkipPrev(zja zjaVar) {
        sk9 remoteMediaClient;
        if (!(zjaVar instanceof we1) || (remoteMediaClient = getRemoteMediaClient((we1) zjaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        raf.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            sk9.x(new cpd(remoteMediaClient, (byte) 1));
        } else {
            sk9.t();
        }
    }

    public void onReceiveActionTogglePlayback(zja zjaVar) {
        if (zjaVar instanceof we1) {
            togglePlayback((we1) zjaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
