package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                if (MediaController.x().G()) {
                    MediaController.x().Q(MediaController.x().y0);
                    return;
                } else {
                    MediaController.x().P(MediaController.x().y0, true);
                    return;
                }
            }
            if (keyCode == 87) {
                MediaController.x().S(false);
                return;
            }
            if (keyCode == 88) {
                MediaController.x().T();
                return;
            } else if (keyCode == 126) {
                MediaController.x().Q(MediaController.x().y0);
                return;
            } else {
                if (keyCode == 127) {
                    MediaController.x().P(MediaController.x().y0, true);
                }
                return;
            }
        }
        String action = intent.getAction();
        action.getClass();
        switch (action) {
            case "org.telegram.android.musicplayer.repeat":
                hwa.D((hwa.O0 + 1) % 3);
                break;
            case "org.telegram.android.musicplayer.close":
                MediaController.x().l(true, true, false, false);
                break;
            case "org.telegram.android.musicplayer.pause":
            case "android.media.AUDIO_BECOMING_NOISY":
                MediaController.x().P(MediaController.x().y0, true);
                break;
            case "org.telegram.android.musicplayer.next":
                MediaController.x().S(false);
                break;
            case "org.telegram.android.musicplayer.play":
                MediaController.x().Q(MediaController.x().y0);
                break;
            case "org.telegram.android.musicplayer.previous":
                MediaController.x().T();
                break;
            case "org.telegram.android.musicplayer.shuffle":
                if (!hwa.J0) {
                    MediaController.x().j0(2);
                    break;
                } else {
                    MediaController.x().j0(0);
                    break;
                }
        }
    }
}
