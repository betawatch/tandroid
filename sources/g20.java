// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class g20 extends AudioDeviceCallback {
    public final /* synthetic */ i20 a;

    public g20(i20 i20Var) {
        this.a = i20Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.q();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        i20 i20Var = this.a;
        if (ghe.m(audioDeviceInfoArr, (AudioDeviceInfo) i20Var.s)) {
            i20Var.s = null;
        }
        i20Var.q();
    }
}
