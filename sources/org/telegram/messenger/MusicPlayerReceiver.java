package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                if (MediaController.y().F()) {
                    MediaController.y().U(MediaController.y().v0);
                    return;
                } else {
                    MediaController.y().T(MediaController.y().v0, true);
                    return;
                }
            }
            if (keyCode == 87) {
                MediaController.y().W(false);
                return;
            }
            if (keyCode == 88) {
                MediaController.y().X();
                return;
            } else if (keyCode == 126) {
                MediaController.y().U(MediaController.y().v0);
                return;
            } else {
                if (keyCode == 127) {
                    MediaController.y().T(MediaController.y().v0, true);
                }
                return;
            }
        }
        String action = intent.getAction();
        action.getClass();
        switch (action) {
            case "org.telegram.android.musicplayer.repeat":
                mka.D((mka.N0 + 1) % 3);
                break;
            case "org.telegram.android.musicplayer.close":
                MediaController.y().m(true, true, false, false);
                break;
            case "org.telegram.android.musicplayer.pause":
            case "android.media.AUDIO_BECOMING_NOISY":
                MediaController.y().T(MediaController.y().v0, true);
                break;
            case "org.telegram.android.musicplayer.next":
                MediaController.y().W(false);
                break;
            case "org.telegram.android.musicplayer.play":
                MediaController.y().U(MediaController.y().v0);
                break;
            case "org.telegram.android.musicplayer.previous":
                MediaController.y().X();
                break;
            case "org.telegram.android.musicplayer.shuffle":
                if (!mka.I0) {
                    MediaController.y().m0(2);
                    break;
                } else {
                    MediaController.y().m0(0);
                    break;
                }
        }
    }
}
