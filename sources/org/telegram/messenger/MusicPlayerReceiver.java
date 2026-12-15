package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                if (MediaController.y().G()) {
                    MediaController.y().Q(MediaController.y().v0);
                    return;
                } else {
                    MediaController.y().P(MediaController.y().v0, true);
                    return;
                }
            }
            if (keyCode == 87) {
                MediaController.y().S(false);
                return;
            }
            if (keyCode == 88) {
                MediaController.y().T();
                return;
            } else if (keyCode == 126) {
                MediaController.y().Q(MediaController.y().v0);
                return;
            } else {
                if (keyCode == 127) {
                    MediaController.y().P(MediaController.y().v0, true);
                }
                return;
            }
        }
        String action = intent.getAction();
        action.getClass();
        switch (action) {
            case "org.telegram.android.musicplayer.repeat":
                goa.D((goa.O0 + 1) % 3);
                break;
            case "org.telegram.android.musicplayer.close":
                MediaController.y().l(true, true, false, false);
                break;
            case "org.telegram.android.musicplayer.pause":
            case "android.media.AUDIO_BECOMING_NOISY":
                MediaController.y().P(MediaController.y().v0, true);
                break;
            case "org.telegram.android.musicplayer.next":
                MediaController.y().S(false);
                break;
            case "org.telegram.android.musicplayer.play":
                MediaController.y().Q(MediaController.y().v0);
                break;
            case "org.telegram.android.musicplayer.previous":
                MediaController.y().T();
                break;
            case "org.telegram.android.musicplayer.shuffle":
                if (!goa.J0) {
                    MediaController.y().j0(2);
                    break;
                } else {
                    MediaController.y().j0(0);
                    break;
                }
        }
    }
}
