package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
    private static final jq6 log = new jq6(TAG, null);

    private static tp9 getRemoteMediaClient(rf1 rf1Var) {
        if (rf1Var == null || !rf1Var.b()) {
            return null;
        }
        mif.e("Must be called from the main thread.");
        return rf1Var.j;
    }

    private void seek(rf1 rf1Var, long j) {
        tp9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(rf1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new q87(remoteMediaClient.a() + j));
    }

    private void togglePlayback(rf1 rf1Var) {
        tp9 remoteMediaClient = getRemoteMediaClient(rf1Var);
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
        gra b;
        aqa d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = nf1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(aqa aqaVar, long j) {
        if (aqaVar instanceof rf1) {
            seek((rf1) aqaVar, j);
        }
    }

    public void onReceiveActionMediaButton(aqa aqaVar, Intent intent) {
        if ((aqaVar instanceof rf1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            mif.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((rf1) aqaVar);
            }
        }
    }

    public void onReceiveActionRewind(aqa aqaVar, long j) {
        if (aqaVar instanceof rf1) {
            seek((rf1) aqaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(aqa aqaVar) {
        tp9 remoteMediaClient;
        if (!(aqaVar instanceof rf1) || (remoteMediaClient = getRemoteMediaClient((rf1) aqaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        mif.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            tp9.x(new hwd(remoteMediaClient, (byte) 2));
        } else {
            tp9.t();
        }
    }

    public void onReceiveActionSkipPrev(aqa aqaVar) {
        tp9 remoteMediaClient;
        if (!(aqaVar instanceof rf1) || (remoteMediaClient = getRemoteMediaClient((rf1) aqaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        mif.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            tp9.x(new hwd(remoteMediaClient, (byte) 1));
        } else {
            tp9.t();
        }
    }

    public void onReceiveActionTogglePlayback(aqa aqaVar) {
        if (aqaVar instanceof rf1) {
            togglePlayback((rf1) aqaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
