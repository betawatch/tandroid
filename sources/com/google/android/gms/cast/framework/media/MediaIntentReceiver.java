package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
    private static final bl6 log = new bl6(TAG, null);

    private static ui9 getRemoteMediaClient(af1 af1Var) {
        if (af1Var == null || !af1Var.b()) {
            return null;
        }
        j7f.e("Must be called from the main thread.");
        return af1Var.j;
    }

    private void seek(af1 af1Var, long j) {
        ui9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(af1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new v27(remoteMediaClient.a() + j));
    }

    private void togglePlayback(af1 af1Var) {
        ui9 remoteMediaClient = getRemoteMediaClient(af1Var);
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
        gja b;
        aia d;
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

    public void onReceiveActionForward(aia aiaVar, long j) {
        if (aiaVar instanceof af1) {
            seek((af1) aiaVar, j);
        }
    }

    public void onReceiveActionMediaButton(aia aiaVar, Intent intent) {
        if ((aiaVar instanceof af1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            j7f.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((af1) aiaVar);
            }
        }
    }

    public void onReceiveActionRewind(aia aiaVar, long j) {
        if (aiaVar instanceof af1) {
            seek((af1) aiaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(aia aiaVar) {
        ui9 remoteMediaClient;
        if (!(aiaVar instanceof af1) || (remoteMediaClient = getRemoteMediaClient((af1) aiaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        j7f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            ui9.x(new qld(remoteMediaClient, (byte) 2));
        } else {
            ui9.t();
        }
    }

    public void onReceiveActionSkipPrev(aia aiaVar) {
        ui9 remoteMediaClient;
        if (!(aiaVar instanceof af1) || (remoteMediaClient = getRemoteMediaClient((af1) aiaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        j7f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            ui9.x(new qld(remoteMediaClient, (byte) 1));
        } else {
            ui9.t();
        }
    }

    public void onReceiveActionTogglePlayback(aia aiaVar) {
        if (aiaVar instanceof af1) {
            togglePlayback((af1) aiaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
