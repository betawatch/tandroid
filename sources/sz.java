// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sz extends AudioDeviceCallback {
    public final /* synthetic */ uz a;

    public sz(uz uzVar) {
        this.a = uzVar;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.l();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        uz uzVar = this.a;
        if (egc.l(audioDeviceInfoArr, (AudioDeviceInfo) uzVar.s)) {
            uzVar.s = null;
        }
        uzVar.l();
    }
}
