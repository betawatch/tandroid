package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
    private static final mf6 log = new mf6(TAG, null);

    private static dc9 getRemoteMediaClient(od1 od1Var) {
        if (od1Var == null || !od1Var.b()) {
            return null;
        }
        vye.e("Must be called from the main thread.");
        return od1Var.j;
    }

    private void seek(od1 od1Var, long j) {
        dc9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(od1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new wx6(remoteMediaClient.a() + j));
    }

    private void togglePlayback(od1 od1Var) {
        dc9 remoteMediaClient = getRemoteMediaClient(od1Var);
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
        oca b;
        iba d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = kd1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(iba ibaVar, long j) {
        if (ibaVar instanceof od1) {
            seek((od1) ibaVar, j);
        }
    }

    public void onReceiveActionMediaButton(iba ibaVar, Intent intent) {
        if ((ibaVar instanceof od1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            vye.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((od1) ibaVar);
            }
        }
    }

    public void onReceiveActionRewind(iba ibaVar, long j) {
        if (ibaVar instanceof od1) {
            seek((od1) ibaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(iba ibaVar) {
        dc9 remoteMediaClient;
        if (!(ibaVar instanceof od1) || (remoteMediaClient = getRemoteMediaClient((od1) ibaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        vye.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            dc9.x(new ndd(remoteMediaClient, (byte) 2));
        } else {
            dc9.t();
        }
    }

    public void onReceiveActionSkipPrev(iba ibaVar) {
        dc9 remoteMediaClient;
        if (!(ibaVar instanceof od1) || (remoteMediaClient = getRemoteMediaClient((od1) ibaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        vye.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            dc9.x(new ndd(remoteMediaClient, (byte) 1));
        } else {
            dc9.t();
        }
    }

    public void onReceiveActionTogglePlayback(iba ibaVar) {
        if (ibaVar instanceof od1) {
            togglePlayback((od1) ibaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
