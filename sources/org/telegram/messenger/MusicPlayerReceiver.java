package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                if (MediaController.z().G()) {
                    MediaController.z().W(MediaController.z().v0);
                    return;
                } else {
                    MediaController.z().V(MediaController.z().v0, true);
                    return;
                }
            }
            if (keyCode == 87) {
                MediaController.z().Y(false);
                return;
            }
            if (keyCode == 88) {
                MediaController.z().Z();
                return;
            } else if (keyCode == 126) {
                MediaController.z().W(MediaController.z().v0);
                return;
            } else {
                if (keyCode == 127) {
                    MediaController.z().V(MediaController.z().v0, true);
                }
                return;
            }
        }
        String action = intent.getAction();
        action.getClass();
        switch (action) {
            case "org.telegram.android.musicplayer.repeat":
                kha.D((kha.O0 + 1) % 3);
                break;
            case "org.telegram.android.musicplayer.close":
                MediaController.z().m(true, true, false, false);
                break;
            case "org.telegram.android.musicplayer.pause":
            case "android.media.AUDIO_BECOMING_NOISY":
                MediaController.z().V(MediaController.z().v0, true);
                break;
            case "org.telegram.android.musicplayer.next":
                MediaController.z().Y(false);
                break;
            case "org.telegram.android.musicplayer.play":
                MediaController.z().W(MediaController.z().v0);
                break;
            case "org.telegram.android.musicplayer.previous":
                MediaController.z().Z();
                break;
            case "org.telegram.android.musicplayer.shuffle":
                if (!kha.J0) {
                    MediaController.z().o0(2);
                    break;
                } else {
                    MediaController.z().o0(0);
                    break;
                }
        }
    }
}
