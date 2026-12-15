package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
    private static final cl6 log = new cl6(TAG, null);

    private static vi9 getRemoteMediaClient(af1 af1Var) {
        if (af1Var == null || !af1Var.b()) {
            return null;
        }
        l7f.e("Must be called from the main thread.");
        return af1Var.j;
    }

    private void seek(af1 af1Var, long j) {
        vi9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(af1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new w27(remoteMediaClient.a() + j));
    }

    private void togglePlayback(af1 af1Var) {
        vi9 remoteMediaClient = getRemoteMediaClient(af1Var);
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
        hja b;
        bia d;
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

    public void onReceiveActionForward(bia biaVar, long j) {
        if (biaVar instanceof af1) {
            seek((af1) biaVar, j);
        }
    }

    public void onReceiveActionMediaButton(bia biaVar, Intent intent) {
        if ((biaVar instanceof af1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            l7f.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((af1) biaVar);
            }
        }
    }

    public void onReceiveActionRewind(bia biaVar, long j) {
        if (biaVar instanceof af1) {
            seek((af1) biaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(bia biaVar) {
        vi9 remoteMediaClient;
        if (!(biaVar instanceof af1) || (remoteMediaClient = getRemoteMediaClient((af1) biaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        l7f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            vi9.x(new sld(remoteMediaClient, (byte) 2));
        } else {
            vi9.t();
        }
    }

    public void onReceiveActionSkipPrev(bia biaVar) {
        vi9 remoteMediaClient;
        if (!(biaVar instanceof af1) || (remoteMediaClient = getRemoteMediaClient((af1) biaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        l7f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            vi9.x(new sld(remoteMediaClient, (byte) 1));
        } else {
            vi9.t();
        }
    }

    public void onReceiveActionTogglePlayback(bia biaVar) {
        if (biaVar instanceof af1) {
            togglePlayback((af1) biaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
