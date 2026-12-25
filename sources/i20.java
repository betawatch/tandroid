// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class i20 extends AudioDeviceCallback {
    public final /* synthetic */ k20 a;

    public i20(k20 k20Var) {
        this.a = k20Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.q();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        k20 k20Var = this.a;
        if (swc.m(audioDeviceInfoArr, (AudioDeviceInfo) k20Var.s)) {
            k20Var.s = null;
        }
        k20Var.q();
    }
}
