// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        if (ufe.m(audioDeviceInfoArr, (AudioDeviceInfo) i20Var.s)) {
            i20Var.s = null;
        }
        i20Var.q();
    }
}
