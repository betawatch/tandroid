package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
    private static final zl6 log = new zl6(TAG, null);

    private static sj9 getRemoteMediaClient(df1 df1Var) {
        if (df1Var == null || !df1Var.b()) {
            return null;
        }
        ryh.e("Must be called from the main thread.");
        return df1Var.j;
    }

    private void seek(df1 df1Var, long j) {
        sj9 remoteMediaClient;
        if (j == 0 || (remoteMediaClient = getRemoteMediaClient(df1Var)) == null || remoteMediaClient.j() || remoteMediaClient.n()) {
            return;
        }
        remoteMediaClient.q(new e47(remoteMediaClient.a() + j));
    }

    private void togglePlayback(df1 df1Var) {
        sj9 remoteMediaClient = getRemoteMediaClient(df1Var);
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
        bka b;
        aja d;
        String action = intent.getAction();
        log.b("onReceive action: %s", action);
        if (action == null || (d = (b = ze1.c(context).b()).d()) == null) {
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

    public void onReceiveActionForward(aja ajaVar, long j) {
        if (ajaVar instanceof df1) {
            seek((df1) ajaVar, j);
        }
    }

    public void onReceiveActionMediaButton(aja ajaVar, Intent intent) {
        if ((ajaVar instanceof df1) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            ryh.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((df1) ajaVar);
            }
        }
    }

    public void onReceiveActionRewind(aja ajaVar, long j) {
        if (ajaVar instanceof df1) {
            seek((df1) ajaVar, -j);
        }
    }

    public void onReceiveActionSkipNext(aja ajaVar) {
        sj9 remoteMediaClient;
        if (!(ajaVar instanceof df1) || (remoteMediaClient = getRemoteMediaClient((df1) ajaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        ryh.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            sj9.x(new dcg(remoteMediaClient, (byte) 2));
        } else {
            sj9.t();
        }
    }

    public void onReceiveActionSkipPrev(aja ajaVar) {
        sj9 remoteMediaClient;
        if (!(ajaVar instanceof df1) || (remoteMediaClient = getRemoteMediaClient((df1) ajaVar)) == null || remoteMediaClient.n()) {
            return;
        }
        ryh.e("Must be called from the main thread.");
        if (remoteMediaClient.w()) {
            sj9.x(new dcg(remoteMediaClient, (byte) 1));
        } else {
            sj9.t();
        }
    }

    public void onReceiveActionTogglePlayback(aja ajaVar) {
        if (ajaVar instanceof df1) {
            togglePlayback((df1) ajaVar);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
