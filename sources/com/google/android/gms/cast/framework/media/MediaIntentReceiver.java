package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
    private static final ii6 log = new ii6(TAG, null);

    private static ie9 getRemoteMediaClient(oe1 oe1Var) {
        if (oe1Var == null || !oe1Var.b()) {
            return null;
        }
        z6i.e("Must be called from the main thread.");
        return oe1Var.j;
    }

    private void seek(oe1 oe1Var, long j) {
        ie9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(oe1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new g07(remoteMediaClient.a() + j));
    }

    private void togglePlayback(oe1 oe1Var) {
        ie9 remoteMediaClient = getRemoteMediaClient(oe1Var);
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
        tda b;
        tca d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = ke1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(tca tcaVar, long j) {
        if (tcaVar instanceof oe1) {
            seek((oe1) tcaVar, j);
        }
    }

    public void onReceiveActionMediaButton(tca tcaVar, Intent intent) {
        if ((tcaVar instanceof oe1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            z6i.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((oe1) tcaVar);
            }
        }
    }

    public void onReceiveActionRewind(tca tcaVar, long j) {
        if (tcaVar instanceof oe1) {
            seek((oe1) tcaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(tca tcaVar) {
        ie9 remoteMediaClient;
        if (!(tcaVar instanceof oe1) || (remoteMediaClient = getRemoteMediaClient((oe1) tcaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        z6i.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            ie9.x(new sjg(remoteMediaClient, (byte) 2));
        } else {
            ie9.t();
        }
    }

    public void onReceiveActionSkipPrev(tca tcaVar) {
        ie9 remoteMediaClient;
        if (!(tcaVar instanceof oe1) || (remoteMediaClient = getRemoteMediaClient((oe1) tcaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        z6i.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            ie9.x(new sjg(remoteMediaClient, (byte) 1));
        } else {
            ie9.t();
        }
    }

    public void onReceiveActionTogglePlayback(tca tcaVar) {
        if (tcaVar instanceof oe1) {
            togglePlayback((oe1) tcaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
