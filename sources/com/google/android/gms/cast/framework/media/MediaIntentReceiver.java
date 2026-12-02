package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
    private static final oh6 log = new oh6(TAG, null);

    private static pe9 getRemoteMediaClient(ae1 ae1Var) {
        if (ae1Var == null || !ae1Var.b()) {
            return null;
        }
        x1f.e("Must be called from the main thread.");
        return ae1Var.j;
    }

    private void seek(ae1 ae1Var, long j) {
        pe9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(ae1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new vz6(remoteMediaClient.a() + j));
    }

    private void togglePlayback(ae1 ae1Var) {
        pe9 remoteMediaClient = getRemoteMediaClient(ae1Var);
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
        zea b;
        tda d;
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

    public void onReceiveActionForward(tda tdaVar, long j) {
        if (tdaVar instanceof ae1) {
            seek((ae1) tdaVar, j);
        }
    }

    public void onReceiveActionMediaButton(tda tdaVar, Intent intent) {
        if ((tdaVar instanceof ae1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            x1f.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((ae1) tdaVar);
            }
        }
    }

    public void onReceiveActionRewind(tda tdaVar, long j) {
        if (tdaVar instanceof ae1) {
            seek((ae1) tdaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(tda tdaVar) {
        pe9 remoteMediaClient;
        if (!(tdaVar instanceof ae1) || (remoteMediaClient = getRemoteMediaClient((ae1) tdaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        x1f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            pe9.x(new jgd(remoteMediaClient, (byte) 2));
        } else {
            pe9.t();
        }
    }

    public void onReceiveActionSkipPrev(tda tdaVar) {
        pe9 remoteMediaClient;
        if (!(tdaVar instanceof ae1) || (remoteMediaClient = getRemoteMediaClient((ae1) tdaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        x1f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            pe9.x(new jgd(remoteMediaClient, (byte) 1));
        } else {
            pe9.t();
        }
    }

    public void onReceiveActionTogglePlayback(tda tdaVar) {
        if (tdaVar instanceof ae1) {
            togglePlayback((ae1) tdaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
