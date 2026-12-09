package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
    private static final ek6 log = new ek6(TAG, null);

    private static yh9 getRemoteMediaClient(xe1 xe1Var) {
        if (xe1Var == null || !xe1Var.b()) {
            return null;
        }
        o5f.e("Must be called from the main thread.");
        return xe1Var.j;
    }

    private void seek(xe1 xe1Var, long j) {
        yh9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(xe1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new k27(remoteMediaClient.a() + j));
    }

    private void togglePlayback(xe1 xe1Var) {
        yh9 remoteMediaClient = getRemoteMediaClient(xe1Var);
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
        bia b;
        vga d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = te1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(vga vgaVar, long j) {
        if (vgaVar instanceof xe1) {
            seek((xe1) vgaVar, j);
        }
    }

    public void onReceiveActionMediaButton(vga vgaVar, Intent intent) {
        if ((vgaVar instanceof xe1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            o5f.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((xe1) vgaVar);
            }
        }
    }

    public void onReceiveActionRewind(vga vgaVar, long j) {
        if (vgaVar instanceof xe1) {
            seek((xe1) vgaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(vga vgaVar) {
        yh9 remoteMediaClient;
        if (!(vgaVar instanceof xe1) || (remoteMediaClient = getRemoteMediaClient((xe1) vgaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        o5f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            yh9.x(new vjd(remoteMediaClient, (byte) 2));
        } else {
            yh9.t();
        }
    }

    public void onReceiveActionSkipPrev(vga vgaVar) {
        yh9 remoteMediaClient;
        if (!(vgaVar instanceof xe1) || (remoteMediaClient = getRemoteMediaClient((xe1) vgaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        o5f.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            yh9.x(new vjd(remoteMediaClient, (byte) 1));
        } else {
            yh9.t();
        }
    }

    public void onReceiveActionTogglePlayback(vga vgaVar) {
        if (vgaVar instanceof xe1) {
            togglePlayback((xe1) vgaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
