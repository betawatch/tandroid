package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                pxa.F((pxa.O0 + 1) % 3);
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
                if (!pxa.J0) {
                    MediaController.x().j0(2);
                    break;
                } else {
                    MediaController.x().j0(0);
                    break;
                }
        }
    }
}
