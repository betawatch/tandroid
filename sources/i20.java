// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class i20 extends AudioDeviceCallback {
    public final /* synthetic */ k20 a;

    public i20(k20 k20Var) {
        this.a = k20Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.p();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        k20 k20Var = this.a;
        if (ayc.m(audioDeviceInfoArr, (AudioDeviceInfo) k20Var.s)) {
            k20Var.s = null;
        }
        k20Var.p();
    }
}
