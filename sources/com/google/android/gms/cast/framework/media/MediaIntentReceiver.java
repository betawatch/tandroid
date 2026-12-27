package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
    private static final jr6 log = new jr6(TAG, null);

    private static gq9 getRemoteMediaClient(kg1 kg1Var) {
        if (kg1Var == null || !kg1Var.b()) {
            return null;
        }
        t2h.e("Must be called from the main thread.");
        return kg1Var.j;
    }

    private void seek(kg1 kg1Var, long j) {
        gq9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(kg1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new g97(remoteMediaClient.a() + j));
    }

    private void togglePlayback(kg1 kg1Var) {
        gq9 remoteMediaClient = getRemoteMediaClient(kg1Var);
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
        qra b;
        kqa d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = gg1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(kqa kqaVar, long j) {
        if (kqaVar instanceof kg1) {
            seek((kg1) kqaVar, j);
        }
    }

    public void onReceiveActionMediaButton(kqa kqaVar, Intent intent) {
        if ((kqaVar instanceof kg1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            t2h.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((kg1) kqaVar);
            }
        }
    }

    public void onReceiveActionRewind(kqa kqaVar, long j) {
        if (kqaVar instanceof kg1) {
            seek((kg1) kqaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(kqa kqaVar) {
        gq9 remoteMediaClient;
        if (!(kqaVar instanceof kg1) || (remoteMediaClient = getRemoteMediaClient((kg1) kqaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        t2h.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            gq9.x(new ngf(remoteMediaClient, (byte) 2));
        } else {
            gq9.t();
        }
    }

    public void onReceiveActionSkipPrev(kqa kqaVar) {
        gq9 remoteMediaClient;
        if (!(kqaVar instanceof kg1) || (remoteMediaClient = getRemoteMediaClient((kg1) kqaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        t2h.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            gq9.x(new ngf(remoteMediaClient, (byte) 1));
        } else {
            gq9.t();
        }
    }

    public void onReceiveActionTogglePlayback(kqa kqaVar) {
        if (kqaVar instanceof kg1) {
            togglePlayback((kg1) kqaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
