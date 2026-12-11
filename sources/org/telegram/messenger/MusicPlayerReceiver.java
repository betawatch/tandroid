package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class MusicPlayerReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent keyEvent;
        if (intent.getAction().equals("android.intent.action.MEDIA_BUTTON")) {
            if (intent.getExtras() == null || (keyEvent = (KeyEvent) intent.getExtras().get("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
                return;
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 79 || keyCode == 85) {
                if (MediaController.y().H()) {
                    MediaController.y().R(MediaController.y().v0);
                    return;
                } else {
                    MediaController.y().Q(MediaController.y().v0, true);
                    return;
                }
            }
            if (keyCode == 87) {
                MediaController.y().T(false);
                return;
            }
            if (keyCode == 88) {
                MediaController.y().U();
                return;
            } else if (keyCode == 126) {
                MediaController.y().R(MediaController.y().v0);
                return;
            } else {
                if (keyCode == 127) {
                    MediaController.y().Q(MediaController.y().v0, true);
                }
                return;
            }
        }
        String action = intent.getAction();
        action.getClass();
        switch (action) {
            case "org.telegram.android.musicplayer.repeat":
                uma.D((uma.N0 + 1) % 3);
                break;
            case "org.telegram.android.musicplayer.close":
                MediaController.y().l(true, true, false, false);
                break;
            case "org.telegram.android.musicplayer.pause":
            case "android.media.AUDIO_BECOMING_NOISY":
                MediaController.y().Q(MediaController.y().v0, true);
                break;
            case "org.telegram.android.musicplayer.next":
                MediaController.y().T(false);
                break;
            case "org.telegram.android.musicplayer.play":
                MediaController.y().R(MediaController.y().v0);
                break;
            case "org.telegram.android.musicplayer.previous":
                MediaController.y().U();
                break;
            case "org.telegram.android.musicplayer.shuffle":
                if (!uma.I0) {
                    MediaController.y().k0(2);
                    break;
                } else {
                    MediaController.y().k0(0);
                    break;
                }
        }
    }
}
